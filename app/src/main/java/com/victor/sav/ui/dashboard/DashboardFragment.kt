package com.victor.sav.ui.dashboard
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.victor.sav.CartViewModel
import com.victor.sav.CustomAdapter
import com.victor.sav.R

class DashboardFragment : Fragment() {
    private val cartViewModel: CartViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val dashboardViewModel =
            ViewModelProvider(this).get(DashboardViewModel::class.java)
        val root: View = inflater.inflate(R.layout.fragment_dashboard, container, false)
        val recyclerView: RecyclerView = root.findViewById(R.id.RecicledViwe1)
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = CustomAdapter { cartItem ->
            cartViewModel.addToCart(cartItem)
            Toast.makeText(requireContext(), "${cartItem.title} agregado al carrito", Toast.LENGTH_SHORT).show()
        }
        dashboardViewModel.text.observe(viewLifecycleOwner) {
        }
        return root
    }
}
