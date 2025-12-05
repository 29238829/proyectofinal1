package com.victor.sav

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Button
import androidx.recyclerview.widget.RecyclerView

class CustomAdapter(
    private val onAddToCart: (CartItem) -> Unit
): RecyclerView.Adapter<CustomAdapter.ViewHolder>() {

    val titles = arrayOf(
        "Camisa Oxford con botones",
        "Camisa de vestir",
        "Camisa de cuello cubano",
        "Sobrecamisa",
        "Camisa de franela",
        "Camisa de oficina",
        "Camisa Chambray",
        "Camiseta de manga corta",
        "Camisa vaquera",
        "Polo"
    )
    val details = arrayOf(
        "Un verdadero activo sartorial, la camisa Oxford con botones es un clásico de la moda masculina que ha resistido la prueba del tiempo.",
        "Todo hombre necesita una camisa de vestir en su guardarropa para esas ocasiones formales que requieren un toque de elegancia.",
        "Buscando agregar un toque de brisa verano estilo a tu guardarropa? La camisa de cuello cubano es la respuesta.",
        "Saber cómo combinar eficazmente tu look es una habilidad importante en el arsenal de la moda del hombre moderno y la sobrecamisa es el lugar perfecto para empezar.",
        "Estas camisas son muy suaves, cómodas y cálidas. Están hechas de un tejido que proviene del algodón al que se le aplica un cepillado para darle un toque suave que retiene mejor el calor6.",
        "Estas camisas son ideales para un entorno de trabajo formal. Suelen ser de colores sólidos como blanco, negro o azul, aunque también pueden tener estampados sutiles como rayas o cuadros",
        "El chambray es un tipo de tejido que a menudo se confunde con el denim debido a su apariencia similar. Está compuesto principalmente de algodón, lo que le otorga su suavidad y transpirabilidad características",
        "Las camisetas de manga corta son una prenda básica en cualquier guardarropa. Son ideales para el clima cálido y vienen en una variedad de colores y estilos",
        "También conocida como camisa de denim, es una prenda clásica que nunca pasa de moda. Suelen ser de color azul, pero también pueden encontrarse en una variedad de colores y lavados.",
        " Las polos son camisetas con cuello y una hilera corta de botones en el frente. Suelen ser de algodón o una mezcla de algodón y pueden ser lisas o tener estampados. Son una opción popular para ocasiones casuales o semi-formales."
    )
    val imagenes = intArrayOf(
        R.drawable.uno,
        R.drawable.img_6,
        R.drawable.img_7,
        R.drawable.img_8,
        R.drawable.img_9,
        R.drawable.img_10,
        R.drawable.img_11,
        R.drawable.img_12,
        R.drawable.img_13,
        R.drawable.img_14
    )
    val prices = doubleArrayOf(
        150.00,
        180.00,
        160.00,
        170.00,
        140.00,
        190.00,
        165.00,
        120.00,
        175.00,
        155.00
    )

    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): CustomAdapter.ViewHolder {
        val v = LayoutInflater.from(viewGroup.context).inflate(R.layout.card_layout, viewGroup, false)
        return ViewHolder(v)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        viewHolder.itemTitle.text = titles[i]
        viewHolder.itemDetail.text = details[i]
        viewHolder.itemImage.setImageResource(imagenes[i])

        viewHolder.btnAddToCart.setOnClickListener {
            val cartItem = CartItem(
                id = i,
                title = titles[i],
                details = details[i],
                imageResourceId = imagenes[i],
                price = prices[i]
            )
            onAddToCart(cartItem)
        }
    }

    override fun getItemCount(): Int {
        return titles.size
    }

    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var itemImage: ImageView = itemView.findViewById(R.id.item_image)
        var itemTitle: TextView = itemView.findViewById(R.id.item_text)
        var itemDetail: TextView = itemView.findViewById(R.id.item_detalles)
        var btnAddToCart: Button = itemView.findViewById(R.id.btnAddToCart)
    }
}
