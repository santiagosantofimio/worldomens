# Datos para subir cada archivo: World Omens 2.1.1

Valores para el formulario de Modrinth o CurseForge, en inglés como la página del mod. En todos:

- **Release channel / Release type:** Release
- **Environment:** server (required), client (optional). El mod va solo en el servidor; los clientes vanilla pueden entrar. En CurseForge, marca *Server* y *Client*.
- **Changelog:** el de abajo, el mismo para todas las versiones.

## Archivos del mod

| Archivo | Version name | Version number | Loader | Game version | Java | Dependencias |
|---|---|---|---|---|---|---|
| `26.3/worldomens-fabric-26.3-2.1.1.jar` | World Omens 2.1.1 for Fabric 26.3 | `2.1.1+26.3-fabric` | Fabric | 26.3 | 25 | Fabric API (required), Fabric Loader 0.19.5+ |
| `26.3/worldomens-neoforge-26.3-2.1.1.jar` | World Omens 2.1.1 for NeoForge 26.3 | `2.1.1+26.3-neoforge` | NeoForge | 26.3 | 25 | NeoForge 26.3.0.101+ |
| `26.3/worldomens-forge-26.3-2.1.1.jar` | World Omens 2.1.1 for Forge 26.3 | `2.1.1+26.3-forge` | Forge | 26.3 | 25 | Forge 66.1.2+ |
| `26.1.2/worldomens-fabric-26.1.2-2.1.1.jar` | World Omens 2.1.1 for Fabric 26.1.2 | `2.1.1+26.1.2-fabric` | Fabric | 26.1.2 | 25 | Fabric API (required), Fabric Loader 0.19.5+ |
| `26.1.2/worldomens-neoforge-26.1.2-2.1.1.jar` | World Omens 2.1.1 for NeoForge 26.1.2 | `2.1.1+26.1.2-neoforge` | NeoForge | 26.1.2 | 25 | NeoForge 26.1.2.126+ |
| `26.1.2/worldomens-forge-26.1.2-2.1.1.jar` | World Omens 2.1.1 for Forge 26.1.2 | `2.1.1+26.1.2-forge` | Forge | 26.1.2 | 25 | Forge 64.1.5+ |
| `1.21.11/worldomens-fabric-1.21.11-2.1.1.jar` | World Omens 2.1.1 for Fabric 1.21.11 | `2.1.1+1.21.11-fabric` | Fabric | 1.21.11 | 21 | Fabric API (required), Fabric Loader 0.19.5+ |
| `1.21.11/worldomens-neoforge-1.21.11-2.1.1.jar` | World Omens 2.1.1 for NeoForge 1.21.11 | `2.1.1+1.21.11-neoforge` | NeoForge | 1.21.11 | 21 | NeoForge 21.11.48+ |
| `1.21.11/worldomens-forge-1.21.11-2.1.1.jar` | World Omens 2.1.1 for Forge 1.21.11 | `2.1.1+1.21.11-forge` | Forge | 1.21.11 | 21 | Forge 61.2.4+ |
| `1.18.2/worldomens-fabric-1.18.2-2.1.1.jar` | World Omens 2.1.1 for Fabric 1.18.2 | `2.1.1+1.18.2-fabric` | Fabric | 1.18.2 | 17 | Fabric API (required), Fabric Loader 0.19.5+ |
| `1.18.2/worldomens-forge-1.18.2-2.1.1.jar` | World Omens 2.1.1 for Forge 1.18.2 | `2.1.1+1.18.2-forge` | Forge | 1.18.2 | 17 | Forge 40.3.12+ |
| `1.16.5/worldomens-fabric-1.16.5-2.1.1.jar` | World Omens 2.1.1 for Fabric 1.16.5 | `2.1.1+1.16.5-fabric` | Fabric | 1.16.5 | 8 | Fabric API (required), Fabric Loader 0.19.5+ |
| `1.16.5/worldomens-forge-1.16.5-2.1.1.jar` | World Omens 2.1.1 for Forge 1.16.5 | `2.1.1+1.16.5-forge` | Forge | 1.16.5 | 8 | Forge 36.2.42+ |

NeoForge no existe para 1.18.2 ni 1.16.5. Los jars de 1.16.5 funcionan con Java 8 (y con versiones más nuevas).

## Changelog (todas las versiones)

Markdown para Modrinth:

```markdown
## World Omens 2.1.1

The final art for the new content from 2.1.0.

- New 3D models for the Piglin Warchief and The Tidecaller, and new icons for the Warchief's Cleaver and the Tidecaller's Conch. Update the resource pack together with the mod.
- Fixed: The Tidecaller no longer catches fire in daylight.
```

En Fabric: `- Requires Fabric API.`

Texto plano para CurseForge:

```text
World Omens 2.1.1

The final art for the new content from 2.1.0.

- New 3D models for the Piglin Warchief and The Tidecaller, and new icons for the Warchief's Cleaver and the Tidecaller's Conch. Update the resource pack together with the mod.
- Fixed: The Tidecaller no longer catches fire in daylight.
```

En Fabric: `- Requires Fabric API.`

## Resource packs

Los cinco `.zip` de 2.1.1 (`worldomens-2.1.1+<minecraft>-resourcepack.zip`) hay que subirlos de nuevo: traen los modelos, textos y logros nuevos. Los de 1.18.2 y 1.16.5 de 2.0.0 no aplicaban los modelos de reliquias y criaturas (sus números de modelo salían del id viejo): estos sí.

## Comprobado

- Pruebas del juego: aprobadas en 26.3 Fabric (con una comprobación nueva de que el Tidecaller no arde), 26.1.2 y 1.21.11. Pruebas unitarias y compilación de las cinco versiones. Las capturas del cliente de 26.3 muestran el jefe Piglin Warchief, el Tidecaller y las dos reliquias con el arte nuevo.
- El arte nuevo (modelos 3D de los dos jefes e iconos de las dos reliquias) viene de tus archivos de Meshy, convertido a modelos de bloques. El modelo de la reliquia en la mano es el icono extruido de Minecraft, no un modelo 3D.
- Los jars y los resource packs de 2.1.1 se regeneraron: ninguno conserva el nombre viejo y los SHA-1 de los packs coinciden.
- Sin verificar: servidores reales con cliente vanilla, un jugador conectado en cualquier loader, el aspecto en el juego en 26.1.2, 1.21.11, 1.18.2 y 1.16.5 (las capturas son solo de 26.3), y el comportamiento real del Nether y las costas.
