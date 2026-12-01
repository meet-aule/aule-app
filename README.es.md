# Aule App

([English](README.md) | Español)

**Aule es el tutor de IA de código abierto.** Este repositorio tiene las apps para los adultos que acompañan al niño: una app nativa de iOS en Swift y una nativa de Android en Kotlin. El aparato es para el niño. La app es para la familia, y nunca se vuelve una segunda pantalla para el niño.

## Estado

Empezamos de nuevo, en nativo. Hoy cada app muestra una bienvenida y abre el tutor en el navegador (`playground.meetaule.com`), que es donde las familias usan Aule ahora. La v0 anterior en Flutter nunca se compiló. Queda en el tag [`flutter-v0`](https://github.com/meet-aule/aule-app/tree/flutter-v0), y sus pantallas y llamadas a la API son la especificación a portar:

1. Ingreso con un código por correo.
2. El consentimiento del padre antes de cualquier dato del niño.
3. Hijos: agregar y editar.
4. Progreso a partir de revisiones y habilidades, y avisos.
5. Privacidad: consentimientos, lo que Aule recuerda, borrar los datos de un hijo o la cuenta.
6. Configuración del aparato: Wi-Fi por Bluetooth y vínculo con la familia.
7. Entrar a una sesión por LiveKit: escuchar o intervenir.

## Estructura

| Ruta | Qué |
|---|---|
| `ios/` | SwiftUI, iOS 17 o superior. `project.yml` es el proyecto; XcodeGen escribe `Aule.xcodeproj`, que no se guarda. |
| `android/` | Kotlin y Jetpack Compose, Android 8 (API 26) o superior. |
| `shared/strings/strings.json` | Todos los textos de las apps, en español (Perú, el predeterminado) e inglés. `tool/strings.py` escribe a partir de él el String Catalog de iOS y los `strings.xml` de Android. |

Las dos apps viven en un solo repositorio porque son un solo producto: las mismas pantallas, la misma API de la plataforma (`meet-aule/aule-sw`, `contracts/`) y los mismos textos, que cambian juntos en un solo pull request. Cada una tiene su propio workflow, que corre solo cuando cambia su carpeta, los textos compartidos o la herramienta.

## Compilar

El CI compila las dos apps en cada pull request: iOS para el simulador en macOS y Android con Gradle en Linux. Para compilar en tu máquina:

```sh
python3 tool/strings.py          # después de cambiar shared/strings/strings.json

cd ios && xcodegen generate && open Aule.xcodeproj   # brew install xcodegen

cd android && gradle :app:assembleDebug              # JDK 17, Gradle 8.14
```

No edites `Localizable.xcstrings` ni `strings.xml` a mano: el CI falla si no coinciden con `strings.json`.

## Identidad

El id de la app es `com.meetaule.aule` en las dos plataformas. Ninguna app respalda los datos de un niño ni muestra una captura de ellos: iOS tapa la ventana en el selector de apps, y Android apaga su captura de recientes y excluye todo del respaldo y de la transferencia entre equipos.

## Licencia

[Apache 2.0](LICENSE).
