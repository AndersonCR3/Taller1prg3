# Administrador de Productos

## Descripción

Este proyecto es una aplicación de consola en Java que permite gestionar productos y pedidos. Implementa un patrón de arquitectura Modelo-Vista-Presentador (MVP) para organizar el código de manera modular y mantenible.

## Características

- Gestión de productos (agregar, listar, buscar)
- Interfaz de consola 
- Estructura de datos personalizada (lista enlazada)
  

## Requisitos

- Java 8 o superior
- JDK instalado en el sistema

## Instalación

1. Clona el repositorio:
   ```
   git clone https://github.com/AndersonCR3/Taller1prg3.git
   ```

2. Navega al directorio del proyecto y crea el directorio bin si no existe:
   ```
   cd Taller1prg3
   mkdir bin
   ```

3. Compila el proyecto:
   ```
   javac -d bin src/co/edu/uptc/*.java src/co/edu/uptc/*/*.java
   ```

4. Ejecuta la aplicación:
   ```
   java -cp bin co.edu.uptc.App
   ```

## Uso

Al ejecutar la aplicación, se mostrará un menú interactivo en la consola con las siguientes opciones:

- Agregar producto
- Listar productos
- Ordenar productos 
- Borrar productos 
- Salir

Sigue las instrucciones en pantalla para interactuar con la aplicación.

## Estructura del Proyecto

```
src/
├── co/edu/uptc/
│   ├── App.java                    # Clase principal
│   ├── interfaces/                 # Interfaces del sistema
│   │   ├── IOrderModel.java
│   │   └── IProductView.java
│   ├── model/                      # Lógica de negocio
│   │   ├── ManagerList.java
│   │   ├── MyList.java
│   │   ├── Node.java
│   │   ├── Order.java
│   │   └── ProductListAdapter.java
│   ├── pojo/                       # Objetos de datos
│   │   └── Product.java
│   ├── presenter/                  # Presentadores (controladores)
│   │   └── ProductPresenter.java
│   └── view/                       # Interfaz de usuario
│       ├── ConsoleProductView.java
│       ├── InputHandler.java
│       ├── MenuCli.java
│       └── ProductPrinter.java
bin/                                # Archivos compilados
README.md                           # Este archivo
```

## Arquitectura

El proyecto sigue el patrón MVP (Modelo-Vista-Presentador):

- **Modelo**: Contiene la lógica de negocio y estructuras de datos
- **Vista**: Maneja la interfaz de usuario (consola)
- **Presentador**: Coordina entre modelo y vista


## Autores

- Anderson Giovany Carreño Rincon - 202023920 
- Carlos Fernando Murillo Sierra - 202310814
