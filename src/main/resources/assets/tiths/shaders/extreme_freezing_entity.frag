#version 120

// Extreme Freezing - entity blue tint shader.
//
// Paired with entity_passthrough.vert (compatibility-profile passthrough).
// That vertex stage mirrors the fixed pipeline so vanilla / Tinkers entity
// models can keep submitting raw vertex arrays / display lists without
// manual attribute binding.
//
// Shared tint pipeline: Inky -> Extreme Freezing -> Oil Immersed -> hurt -> fog.
// All effects use one program and one render lifecycle.
//
// NOTE: keep this file ASCII-only. Some drivers silently mis-parse shader
// sources containing non-ASCII bytes (even inside comments), producing a
// program that links successfully but has no active uniforms.
//
// Height-based gradient (freeze rising from the feet) would need model-space
// Y passed into the fragment stage. That is both conflict-prone and more
// expensive under this pipeline, so the whole entity is tinted pale blue.

uniform sampler2D uTexture;   // texture unit 0: entity texture
uniform sampler2D uLightmap;  // texture unit 1: lightmap
uniform float uInkAmount;     // 0 - 1, ink coverage
uniform float uOilAmount;     // 0 - 1, brown oil coverage
uniform float uFreezeAmount;  // 0 - 1, freeze coverage
uniform vec3 uFreezeColor;    // pale blue freeze color
uniform float uHurt;          // 0 - 1, hurt flash amount

// fog (re-implemented because the fixed-function fog is bypassed)
uniform float uFogEnabled;    // 0 / 1
uniform float uFogMode;       // 0 - linear, 1 - exp, 2 - exp2
uniform vec3 uFogColor;
uniform float uFogStart;
uniform float uFogEnd;
uniform float uFogDensity;

float fogFactor()
{
    float coord = gl_FogFragCoord;

    if (uFogMode < 0.5) // GL_LINEAR
    {
        float range = max(uFogEnd - uFogStart, 0.0001);
        return clamp((coord - uFogStart) / range, 0.0, 1.0);
    }
    else if (uFogMode < 1.5) // GL_EXP
    {
        return clamp(1.0 - exp(-uFogDensity * coord), 0.0, 1.0);
    }
    else // GL_EXP2
    {
        float d = uFogDensity * coord;
        return clamp(1.0 - exp(-d * d), 0.0, 1.0);
    }
}

void main()
{
    // replicate the fixed pipeline: texture * vertex color * lightmap
    vec4 tex = texture2D(uTexture, gl_TexCoord[0].st);
    vec4 light = texture2D(uLightmap, gl_TexCoord[1].st);
    vec4 color = tex * gl_Color * light;

    // Preserve the existing ink look when ink is the only active effect.
    float luma = dot(color.rgb, vec3(0.299, 0.587, 0.114));
    vec3 inked = vec3(0.10, 0.09, 0.16) * (0.30 + 1.10 * luma);
    color.rgb = mix(color.rgb, inked, uInkAmount);
    color.rgb *= 1.0 - 0.35 * uInkAmount;

    // Keep body detail rather than painting a flat blue silhouette.
    luma = dot(color.rgb, vec3(0.299, 0.587, 0.114));
    vec3 frozen = uFreezeColor * (0.45 + 0.90 * luma);

    // blend towards pale blue, then slightly brighten the cold look
    color.rgb = mix(color.rgb, frozen, uFreezeAmount);
    color.rgb = mix(color.rgb, color.rgb * vec3(0.85, 0.95, 1.15), uFreezeAmount * 0.35);

    // Warm brown oil coating, retaining texture and lighting contrast.
    luma = dot(color.rgb, vec3(0.299, 0.587, 0.114));
    vec3 oiled = vec3(0.52, 0.30, 0.10) * (0.35 + 1.05 * luma);
    color.rgb = mix(color.rgb, oiled, uOilAmount);

    // keep the vanilla hurt red flash
    color.rgb = mix(color.rgb, vec3(1.0, 0.05, 0.05), uHurt * 0.6);

    if (uFogEnabled > 0.5)
    {
        color.rgb = mix(color.rgb, uFogColor, fogFactor());
    }

    gl_FragColor = color;
}
