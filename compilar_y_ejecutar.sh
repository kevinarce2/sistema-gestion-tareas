#!/bin/bash
echo "=== Compilando Sistema de Gestion de Tareas ==="

rm -rf out
mkdir out

javac -encoding UTF-8 -d out \
  model/enums/Rol.java \
  model/enums/Prioridad.java \
  model/enums/EstadoTarea.java \
  model/Usuario.java \
  model/Tarea.java \
  ui/MenuPrincipal.java \
  Main.java

if [ $? -eq 0 ]; then
    echo "=== Compilacion exitosa. Ejecutando... ==="
    java -cp out Main
else
    echo "=== Error en la compilacion ==="
    exit 1
fi
