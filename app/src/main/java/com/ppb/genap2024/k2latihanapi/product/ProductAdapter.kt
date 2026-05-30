package com.ppb.genap2024.k2latihanapi

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.ppb.genap2024.k2latihanapi.databinding.ItemProductBinding
import com.ppb.genap2024.k2latihanapi.model.Product

class ProductAdapter(
    private val productList: List<Product>,
    private val onEditClick: (Product) -> Unit,
    private val onDeleteClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }

    override fun getItemCount() = productList.size

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]

        holder.binding.tvProductName.text = product.name
        holder.binding.tvProductDesc.text = product.description ?: "Tidak ada deskripsi"

        val cleanPrice = product.price.toString().toDoubleOrNull()?.toInt() ?: product.price
        holder.binding.tvProductPrice.text = "Rp $cleanPrice"

        Glide.with(holder.itemView.context)
            .load(product.image)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(holder.binding.imgProduct)

        holder.binding.btnEdit.setOnClickListener { onEditClick(product) }
        holder.binding.btnDelete.setOnClickListener { onDeleteClick(product) }
    }
}