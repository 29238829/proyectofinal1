# 🚨 Errores Comunes y Soluciones

## Error 1: "Unresolved reference: CartViewModel"

### Síntomas:
```
Unresolved reference: CartViewModel at DashboardFragment.kt line 17
```

### Causa:
El archivo `CartViewModel.kt` no fue generado correctamente o no está en el paquete correcto.

### Solución:
1. **Verifica que el archivo existe:**
   ```
   app/src/main/java/com/victor/sav/CartViewModel.kt
   ```

2. **Si no existe, cópialo desde:**
   - Comprueba si está en una subcarpeta equivocada

3. **Invalida el caché de Android Studio:**
   - File → Invalidate Caches → Invalidate and Restart

4. **Si aún no funciona, reconstruye:**
   - Build → Clean Project
   - Build → Rebuild Project

---

## Error 2: "Cannot find symbol: class R"

### Síntomas:
```
Cannot find symbol: class R
error: cannot find symbol variable RecyclerView
```

### Causa:
Los archivos de recursos (layouts, strings, etc.) no se generaron.

### Solución:
1. **Verifica que existen todos estos archivos:**
   ```
   ✓ app/src/main/res/layout/fragment_carrito.xml
   ✓ app/src/main/res/layout/card_cart_layout.xml
   ✓ app/src/main/res/drawable/rounded_corner_bg.xml
   ✓ app/src/main/res/values/strings.xml (con "title_carrito")
   ✓ app/src/main/res/menu/bottom_nav_menu.xml (con navigation_carrito)
   ✓ app/src/main/res/navigation/mobile_navigation.xml (con CarritoFragment)
   ```

2. **Sincroniza Gradle:**
   - File → Sync Now

3. **Limpia el proyecto:**
   - Build → Clean Project

4. **Reconstruye:**
   - Build → Rebuild Project

---

## Error 3: "Inflating resource does not exist: layout/fragment_carrito"

### Síntomas:
```
android.view.InflateException: Binary XML file line #1 in ... fragment_carrito:
Error inflating class androidx.recyclerview.widget.RecyclerView
```

### Causa:
El archivo XML tiene un error de sintaxis o referencias incorrectas.

### Solución:
1. **Abre el archivo XML:**
   ```
   app/src/main/res/layout/fragment_carrito.xml
   ```

2. **Verifica que esté bien formado:**
   - No haya etiquetas sin cerrar
   - Todos los IDs sean válidos
   - Todos los recursos referenciados existan

3. **Busca errores en el editor:**
   - Android Studio subraya los errores en rojo
   - Corrígelos uno a uno

4. **Valida el XML:**
   - Click derecho en el archivo → Analyze → Run Inspection by Name
   - Busca "XML" y ejecuta validaciones

---

## Error 4: "No matching signature for method viewModels()"

### Síntomas:
```
No matching signature for method viewModels()
```

### Causa:
Falta agregar la dependencia de fragment-ktx o se usó la versión antigua.

### Solución:
1. **Verifica el archivo `build.gradle.kts`:**
   ```gradle
   implementation(libs.androidx.activity)
   ```

   Debe incluir:
   ```gradle
   implementation(libs.androidx.fragment) // Agregar si falta
   ```

2. **Si aún no funciona, agrega explícitamente:**
   ```gradle
   dependencies {
       // ...
       implementation("androidx.fragment:fragment-ktx:1.6.2")
       // ...
   }
   ```

3. **Sincroniza:**
   - File → Sync Now

---

## Error 5: "Activity MainActivity not found"

### Síntomas:
```
Error: Activity not found: MainActivity
La aplicación no se ejecuta
```

### Causa:
El AndroidManifest.xml tiene referencias incorrectas o falta la MainActivity.

### Solución:
1. **Verifica que MainActivity.kt existe:**
   ```
   app/src/main/java/com/victor/sav/MainActivity.kt
   ```

2. **Revisa el AndroidManifest.xml:**
   ```xml
   <activity android:name=".MainActivity" ... />
   ```

3. **Asegúrate que el LAUNCHER está en MainActivity2:**
   ```xml
   <activity android:name=".MainActivity2" android:exported="true">
       <intent-filter>
           <action android:name="android.intent.action.MAIN" />
           <category android:name="android.intent.category.LAUNCHER" />
       </intent-filter>
   </activity>
   ```

---

## Error 6: "Type mismatch: inferred type is List<CartItem> but RecyclerView was expected"

### Síntomas:
```
Type mismatch: inferred type is List<CartItem> but RecyclerView was expected
```

### Causa:
El adaptador se está pasando incorrectamente.

### Solución:
**En DashboardFragment.kt, la línea debe ser:**
```kotlin
recyclerView.adapter = CustomAdapter { cartItem ->
    cartViewModel.addToCart(cartItem)
    Toast.makeText(requireContext(), "${cartItem.title} agregado al carrito", Toast.LENGTH_SHORT).show()
}
```

NO:
```kotlin
recyclerView.adapter = cartItems  // ❌ Incorrecto
```

---

## Error 7: "Compilation failed: ..."

### Síntomas:
```
Compilation failed with exception: ...
```

### Solución General:
1. **Limpia el proyecto:**
   ```
   Build → Clean Project
   ```

2. **Invalida el caché:**
   ```
   File → Invalidate Caches → Invalidate and Restart
   ```

3. **Sincroniza Gradle:**
   ```
   File → Sync Now
   ```

4. **Aumenta la memoria heap de Gradle:**
   - File → Settings → Build, Execution, Deployment → Gradle
   - En "Gradle VM options" escribe: `-Xmx2048m`

5. **Intenta nuevamente:**
   ```
   Build → Rebuild Project
   ```

---

## Error 8: "JAVA_HOME is not set"

### Síntomas:
```
ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH
```

### Solución:
1. **Abre Android Studio:**
   - File → Project Structure

2. **Configura el JDK:**
   - En la sección "SDK Location"
   - Click en "edit" o "browse"
   - Selecciona una carpeta de JDK 11+ válida

3. **Alternativa: Configura JAVA_HOME en Windows:**
   - Abre PowerShell como administrador
   - Ejecuta:
   ```powershell
   $javaPath = (Get-Command java).Source
   [Environment]::SetEnvironmentVariable('JAVA_HOME', (Split-Path -Parent (Split-Path -Parent $javaPath)), 'User')
   ```

4. **O manualmente:**
   - Windows + Pause → Configuración avanzada del sistema
   - Variables de entorno
   - Crear nueva variable: `JAVA_HOME` = `C:\Program Files\Java\jdk-11`

---

## Error 9: "The app crashes immediately after launching"

### Síntomas:
- La app se abre pero se cierra inmediatamente
- No hay mensaje de error

### Solución:
1. **Abre Logcat:**
   - View → Tool Windows → Logcat

2. **Filtra por tu app:**
   - Selecciona el dispositivo y app en los desplegables

3. **Busca la excepción:**
   - "NullPointerException" → Campo null
   - "IllegalArgumentException" → Parámetro inválido
   - "ClassNotFoundException" → Clase no encontrada

4. **Soluciones comunes:**
   - Si es MainActivity: verifica AndroidManifest.xml
   - Si es CarritoFragment: verifica que exista el layout
   - Si es CartViewModel: verifica que la clase esté correcta

---

## Error 10: "The app won't show the cart tab"

### Síntomas:
- El tab del carrito no aparece en la bottom navigation

### Solución:
1. **Verifica bottom_nav_menu.xml:**
   ```xml
   <item android:id="@+id/navigation_carrito" ... />
   ```

2. **Verifica mobile_navigation.xml:**
   ```xml
   <fragment android:id="@+id/navigation_carrito"
             android:name="com.victor.sav.ui.carrito.CarritoFragment" ... />
   ```

3. **Verifica strings.xml:**
   ```xml
   <string name="title_carrito">Carrito</string>
   ```

4. **Sincroniza Gradle:**
   ```
   File → Sync Now
   ```

5. **Limpia y reconstruye:**
   ```
   Build → Clean Project
   Build → Rebuild Project
   ```

---

## 📋 Checklist Final antes de ejecutar

- [ ] Todos los archivos .kt existen
- [ ] Todos los archivos .xml existen
- [ ] No hay errores de sintaxis (líneas rojas)
- [ ] Gradle se sincroniza correctamente
- [ ] La compilación es exitosa (Build → Make Project)
- [ ] El emulador está iniciado o dispositivo conectado
- [ ] JAVA_HOME está configurado
- [ ] Firebase está habilitado en el proyecto

---

## 🎯 Si Aún Hay Problemas

1. **Revisa los logs en Logcat:**
   - View → Tool Windows → Logcat
   - Busca mensajes de error
   - Copia el stack trace completo

2. **Intenta un clean and rebuild:**
   ```
   Build → Clean Project
   Build → Rebuild Project
   ```

3. **Si persisten los errores:**
   - Toma una captura del error completo
   - Verifica el nombre exacto del error
   - Busca en StackOverflow o Google
   - Revisa la sección de "Solución General"

---

**¡Los errores más comunes están cubiertos aquí! 🚀**
