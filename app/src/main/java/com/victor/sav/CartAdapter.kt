package com.victor.sav

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val cartItems: List<CartItem>,
    private val onQuantityChanged: (itemId: Int, quantity: Int) -> Unit,
    private val onRemoveItem: (itemId: Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val imageView: ImageView = itemView.findViewById(R.id.imageViewProductCart)
        private val titleView: TextView = itemView.findViewById(R.id.textViewTitleCart)
        private val detailsView: TextView = itemView.findViewById(R.id.textViewDetailsCart)
        private val priceView: TextView = itemView.findViewById(R.id.textViewPriceCart)
        private val quantityView: TextView = itemView.findViewById(R.id.textViewQuantityCart)
        private val buttonIncrease: Button = itemView.findViewById(R.id.buttonIncreaseCart)
        private val buttonDecrease: Button = itemView.findViewById(R.id.buttonDecreaseCart)
        private val buttonRemove: Button = itemView.findViewById(R.id.buttonRemoveCart)

        fun bind(item: CartItem) {
            imageView.setImageResource(item.imageResourceId)
            titleView.text = item.title
            detailsView.text = item.details
            priceView.text = "${item.price}"
            quantityView.text = "Cantidad: ${item.quantity}"

            buttonIncrease.setOnClickListener {
                onQuantityChanged(item.id, item.quantity + 1)
            }

            buttonDecrease.setOnClickListener {
                if (item.quantity > 1) {
                    onQuantityChanged(item.id, item.quantity - 1)
                }
            }

            buttonRemove.setOnClickListener {
                onRemoveItem(item.id)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.card_cart_layout,
            parent,
            false
        )
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(cartItems[position])
    }

    override fun getItemCount(): Int = cartItems.size
}
