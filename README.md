# Control de Inventario (Java Swing)

Aplicación de escritorio desarrollada en Java Swing para gestionar operaciones básicas de inventario y usuarios.

## Tecnologías

- Java (JDK 22+)
- Java Swing
- Apache Ant (estructura de proyecto NetBeans)
- MySQL Connector/J

## Estructura del proyecto

```text
src/
  Inventario/
  controlinventario/
  conexion/
  img/
  recursos/
  org/netbeans/lib/awtextra/
```

- `controlinventario.ControlInventario` es el punto de entrada principal.
- `Inventario.PrincipalInventario` contiene la interfaz principal.
- `conexion.Configuracion` define parámetros de conexión a base de datos.

## Requisitos previos

- Tener instalado Java JDK.
- Tener VS Code con estas extensiones:
  - `Extension Pack for Java`
  - `Debugger for Java`
- (Opcional) Tener MySQL local si vas a usar conexión a base de datos.

## Configuración de base de datos

Archivo: `src/conexion/Configuracion.java`

Valores por defecto:

- Base de datos: `controlinventario`
- Usuario: `root`
- Contraseña: vacía
- URL: `jdbc:mysql://localhost/controlinventario`

Si usas otro usuario, puerto o contraseña, actualiza esos valores en ese archivo.

## Ejecutar en VS Code

1. Abre la carpeta del proyecto en VS Code.
2. Espera a que Java termine de indexar.
3. Ve a **Run and Debug**.
4. Selecciona la configuración: `Ejecutar ControlInventario`.
5. Presiona `F5`.

> El proyecto ya incluye `.vscode/settings.json` y `.vscode/launch.json` para facilitar la ejecución.

## Ejecutar por terminal (Windows)

Compilar:

```powershell
New-Item -ItemType Directory -Path out -Force | Out-Null
$srcFiles = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $srcFiles
```

Ejecutar:

```powershell
java -cp "out;src" controlinventario.ControlInventario
```

## Notas

- Este proyecto incluye implementación local de `AbsoluteLayout` para funcionar fuera de NetBeans.
- Las imágenes de la interfaz se cargan desde `src/img`.

## Autor

Proyecto académico de inventario en Java Swing.
