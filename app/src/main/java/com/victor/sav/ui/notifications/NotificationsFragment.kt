package com.victor.sav.ui.notifications

import android.graphics.Bitmap
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder
import com.victor.sav.R
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NotificationsFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val notificationsViewModel =
            ViewModelProvider(this).get(NotificationsViewModel::class.java)

        val root: View = inflater.inflate(R.layout.fragment_notifications, container, false)

        val ivCodigoQR: ImageView = root.findViewById(R.id.ivCodigoQR)
        val etDatos1: EditText = root.findViewById(R.id.etDatos1)
        val etDatos2: EditText = root.findViewById(R.id.etDatos2)
        val etDatos3: EditText = root.findViewById(R.id.etDatos3)
        val etDatos4: EditText = root.findViewById(R.id.etDatos4)
        val etDatos5: EditText = root.findViewById(R.id.etDatos5)
        var btnGenerar: Button = root.findViewById(R.id.btnGenerar)
        var btnDescargarQR: Button = root.findViewById(R.id.btnDescargarQR)
        var cod :String=""
        var qrBitmap: Bitmap? = null

        val roundedDrawable = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = resources.getDimension(R.dimen.corner_radius)
            setColor(resources.getColor(R.color.colorHintText))
        }
        etDatos1.background = roundedDrawable
        etDatos2.background = roundedDrawable
        etDatos3.background = roundedDrawable
        etDatos4.background = roundedDrawable
        etDatos5.background = roundedDrawable

        btnGenerar.setOnClickListener(View.OnClickListener {
            val texto1 = etDatos1.text.toString().trim()
            val texto2 = etDatos2.text.toString().trim()
            val texto3 = etDatos3.text.toString().trim()
            val texto4 = etDatos4.text.toString().trim()
            val texto5 = etDatos5.text.toString().trim()
            if (texto1.isEmpty() || texto2.isEmpty() || texto3.isEmpty() || texto4.isEmpty() || texto5.isEmpty()) {
                Toast.makeText(context, "Por favor, rellena todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                cod = "$texto1*$texto2*$texto3*$texto4*$texto5"
                try {
                    var barcodeEncoder: BarcodeEncoder = BarcodeEncoder()
                    qrBitmap =  barcodeEncoder.encodeBitmap(
                        cod,
                        BarcodeFormat.QR_CODE,
                        550,
                        550)
                    ivCodigoQR.setImageBitmap(qrBitmap)
                    btnDescargarQR.isEnabled = true
                    etDatos1.setText("")
                    etDatos2.setText("")
                    etDatos3.setText("")
                    etDatos4.setText("")
                    etDatos5.setText("")
                } catch (e: Exception){
                    e.printStackTrace()
                }
            }
        }
        )

        btnDescargarQR.setOnClickListener {
            if (qrBitmap != null) {
                try {
                    val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
                    val filename = "QR_$timestamp.png"

                    val picturesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES)
                    if (!picturesDir.exists()) {
                        picturesDir.mkdirs()
                    }

                    val file = File(picturesDir, filename)
                    val fos = FileOutputStream(file)
                    qrBitmap!!.compress(Bitmap.CompressFormat.PNG, 100, fos)
                    fos.close()

                    Toast.makeText(context, "QR descargado: $filename", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(context, "Error al descargar QR: ${e.message}", Toast.LENGTH_SHORT).show()
                    e.printStackTrace()
                }
            } else {
                Toast.makeText(context, "Por favor, genera un QR primero", Toast.LENGTH_SHORT).show()
            }
        }
        notificationsViewModel.text.observe(viewLifecycleOwner) {
        }
        return root
    }
}
