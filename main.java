# 1. Inicializar el repositorio local
git init

# 2. Crear un archivo inicial y hacer el primer commit
echo "# Laboratorio Tema 7 - Calidad de Codigo" > README.md
git add README.md
git commit -m "Commit inicial: agrega README del proyecto"

# 3. Vincular con el repositorio remoto en GitHub y subir cambios
# (Reemplaza la URL con la de tu repositorio creado en GitHub)
git branch -M main
git remote add origin https://github.com/tu-usuario/lab-tema7.git
git push -u origin main

# 4. Crear una nueva rama, trabajar en ella y fusionarla (merge)
git checkout -b feature/figuras
echo "print('Modulo de figuras')" > app.py
git add app.py
git commit -m "Agrega archivo inicial de figuras"

# Volver a la rama principal y fusionar
git checkout main
git merge feature/figuras
git push origin main
