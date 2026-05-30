package com.ppb.genap2024.k2latihanapi

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.ppb.genap2024.k2latihanapi.api.ApiClient
import com.ppb.genap2024.k2latihanapi.databinding.FragmentProductBinding
import com.ppb.genap2024.k2latihanapi.model.Product
import com.ppb.genap2024.k2latihanapi.product.ProductViewModel
import com.ppb.genap2024.k2latihanapi.session.SessionManager

class ProductFragment : Fragment() {

    private var _binding: FragmentProductBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: ProductViewModel
    private lateinit var adapter: ProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sessionManager = SessionManager(requireContext())
        val apiService = ApiClient.getApiService(sessionManager)
        viewModel = ProductViewModel(apiService)

        binding.rvProducts.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProducts.setHasFixedSize(true)

        viewModel.products.observe(viewLifecycleOwner) { productList ->
            if (!productList.isNullOrEmpty()) {
                Log.d("DEBUG_APP", "Data Berhasil Diterima Fragment: ${productList.size} item")

                adapter = ProductAdapter(
                    productList,
                    onEditClick = { product -> showEditDialog(product) },
                    onDeleteClick = { product -> showDeleteDialog(product) }
                )
                binding.rvProducts.adapter = adapter
            } else {
                Log.e("DEBUG_APP", "Data Produk Kosong (List Null/Empty)")
            }
        }

        viewModel.errorMessage.observe(viewLifecycleOwner) { errorMsg ->
            if (!errorMsg.isNullOrEmpty()) {
                Toast.makeText(requireContext(), errorMsg, Toast.LENGTH_LONG).show()
                Log.e("DEBUG_APP", "Error dari ViewModel: $errorMsg")
            }
        }

        viewModel.getProductsFromAPI()

        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        binding.fabAddProduct.setOnClickListener {
            findNavController().navigate(R.id.action_productFragment_to_addProductFragment)
        }
    }

    private fun showEditDialog(product: Product) {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_edit_product, null)

        val etName = dialogView.findViewById<EditText>(R.id.etEditName)
        val etDesc = dialogView.findViewById<EditText>(R.id.etEditDesc)
        val etPrice = dialogView.findViewById<EditText>(R.id.etEditPrice)

        etName.setText(product.name)
        etDesc.setText(product.description)
        etPrice.setText(product.price.toString())

        AlertDialog.Builder(requireContext())
            .setTitle("Edit Produk")
            .setView(dialogView)
            .setPositiveButton("Simpan") { _, _ ->
                val name = etName.text.toString()
                val desc = etDesc.text.toString()
                val price = etPrice.text.toString()
                viewModel.updateProduct(product.id, name, desc, price)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun showDeleteDialog(product: Product) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus Produk")
            .setMessage("Yakin ingin menghapus \"${product.name}\"?")
            .setPositiveButton("Hapus") { _, _ ->
                viewModel.deleteProduct(product.id)
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}