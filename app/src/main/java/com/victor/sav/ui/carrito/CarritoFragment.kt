package com.victor.sav.ui.carrito

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.victor.sav.CartAdapter
import com.victor.sav.CartViewModel
import com.victor.sav.R

class CarritoFragment : Fragment() {

    private val cartViewModel: CartViewModel by activityViewModels()
    private lateinit var cartAdapter: CartAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyMessage: TextView
    private lateinit var totalPriceView: TextView
    private lateinit var buttonCheckout: Button
    private lateinit var buttonClearCart: Button
    private lateinit var checkoutSection: View

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_carrito, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initializeViews(view)
        setupRecyclerView()
        setupObservers()
        setupButtons()
    }

    private fun initializeViews(view: View) {
        recyclerView = view.findViewById(R.id.recyclerViewCarrito)
        emptyMessage = view.findViewById(R.id.emptyCartMessage)
        totalPriceView = view.findViewById(R.id.textViewTotalPrice)
        buttonCheckout = view.findViewById(R.id.buttonCheckout)
        buttonClearCart = view.findViewById(R.id.buttonClearCart)
        checkoutSection = view.findViewById(R.id.checkoutSection)
    }

    private fun setupRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun setupObservers() {
        cartViewModel.cartItems.observe(viewLifecycleOwner) { items ->
            cartAdapter = CartAdapter(items, { itemId, quantity ->
                cartViewModel.updateQuantity(itemId, quantity)
            }, { itemId ->
                cartViewModel.removeFromCart(itemId)
                Toast.makeText(requireContext(), "Producto eliminado", Toast.LENGTH_SHORT).show()
            })
            recyclerView.adapter = cartAdapter

            // Mostrar/ocultar vista vacía
            if (items.isEmpty()) {
                emptyMessage.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
                checkoutSection.visibility = View.GONE
            } else {
                emptyMessage.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                checkoutSection.visibility = View.VISIBLE
            }
        }

        cartViewModel.totalPrice.observe(viewLifecycleOwner) { total ->
            totalPriceView.text = String.format("Q%.2f", total)
        }
    }

    private fun setupButtons() {
        buttonCheckout.setOnClickListener {
            if (cartViewModel.getCartSize() > 0) {
                Toast.makeText(
                    requireContext(),
                    "Compra procesada exitosamente",
                    Toast.LENGTH_SHORT
                ).show()
                cartViewModel.clearCart()
            } else {
                Toast.makeText(
                    requireContext(),
                    "El carrito está vacío",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        buttonClearCart.setOnClickListener {
            cartViewModel.clearCart()
            Toast.makeText(requireContext(), "Carrito vaciado", Toast.LENGTH_SHORT).show()
        }
    }
}
