# Cuaderno de guitarra

App para practicar guitarra: canciones con acordes sobre la letra, transposición, desplazamiento automático, diagramas, sonido de la progresión y entrenador de escala cromática.

La app es una página (`www/index.html`) empaquetada para Android con [Capacitor](https://capacitorjs.com). Además de la versión web, la app puede:

- **Importar una cifra desde un enlace** (Cifra Club, Ultimate Guitar).
- **Recibir «Compartir»** desde otras apps: compartís un enlace y se guarda la canción.
- Mantener la pantalla encendida mientras practicás.

## Instalar en el celular

1. Entrá a la pestaña **Releases** de este repositorio desde el celular.
2. Abrí la última compilación y descargá `app-debug.apk`.
3. Abrilo y permití instalar apps de este origen cuando Android lo pida.

Cada vez que se sube un cambio a `main`, GitHub compila un APK nuevo (tarda unos minutos).

## Desarrollo

La página se edita en `www/index.html`. Para compilar localmente hace falta Android Studio:

```
npm ci
npx cap sync android
npx cap open android
```

Las canciones se guardan en el almacenamiento local de la app. Las cifras que se importan son para uso personal; respetá los términos de cada sitio.
