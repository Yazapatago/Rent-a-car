# Actividad 6: Sistema de Gestión de Alquileres (Rent-A-Car)

Motor de software que calcula el precio de alquiler de diferentes vehículos y
gestiona servicios adicionales (como la recarga de batería), usando interfaces,
métodos `default`, polimorfismo y herencia múltiple de tipos en Java.

## Estructura

```
rent-a-car/
├── src/
│   ├── Alquilable.java      # Interfaz: calcularPrecioAlquiler() + mostrarDetalles() (default)
│   ├── Cargable.java        # Interfaz: cargarBateria()
│   ├── Auto.java            # implements Alquilable
│   ├── Moto.java            # implements Alquilable (10% desc. si días > 5)
│   ├── AutoElectrico.java   # implements Alquilable, Cargable (+$20 mantenimiento)
│   └── App.java             # Clase principal con el código de prueba
├── .gitignore
└── README.md
```

## Conceptos aplicados

- **Interfaces** con método abstracto y método `default` (`Alquilable`).
- **Herencia múltiple de tipos**: `AutoElectrico implements Alquilable, Cargable`.
- **Polimorfismo**: el inventario se recorre usando la interfaz `Alquilable` como tipo.
- **Sobrescritura** (`@Override`) de `calcularPrecioAlquiler` y `mostrarDetalles` en cada clase.
- **`instanceof`** + casting para invocar `cargarBateria()` solo en vehículos `Cargable`.

## Cómo compilar y ejecutar

Desde la raíz del proyecto:

```bash
# Compilar
javac -encoding UTF-8 -d out src/*.java

# Ejecutar
java -cp out App
```

## Salida esperada

```
--- COTIZACIONES DE ALQUILER (7 DÍAS) ---
Auto: Toyota Corolla
Precio total por 7 días: $350.0
-----------------------------------
Moto Cilindrada: Yamaha 300cc (Aplica 10% desc. > 5 días)
Precio total por 7 días: $189.0
-----------------------------------
Auto Eléctrico: Tesla Model 3 (Incluye seguro de batería)
Precio total por 7 días: $580.0
-----------------------------------

--- ZONA DE RECARGA ---
Conectando el Tesla Model 3 a la estación de carga rápida... ¡Batería al 100%!
```
