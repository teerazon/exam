package com.nonthakorn.a12_nonthakorn

class ProductAdapter(
    private val productList: List<Product>,
    private val onItemClick: (Product) -> Unit // ฟังก์ชันสำหรับส่งค่ากลับเมื่อคลิก
) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvProductName)
        val price: TextView = view.findViewById(R.id.tvProductPrice)
        val image: ImageView = view.findViewById(R.id.imgProduct)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = productList[position]
        holder.name.text = product.name
        holder.price.text = "${product.price} บาท"
        holder.image.setImageResource(product.imageRes)

        // ข้อ 3: เมื่อคลิกที่รายการสินค้า
        holder.itemView.setOnClickListener { onItemClick(product) }
    }

    override fun getItemCount() = productList.size
}