package com.example.project260.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.project260.Helper.ChangeNumberItemsListener
import com.example.project260.Helper.ManagmentCart
import com.example.project260.databinding.ViewholderCartBinding
import com.example.project260.domain.ItemsModel

class CartAdapter(private val listItemSelected: ArrayList<ItemsModel>,
                  context: Context,
                  var changeNumberItemsListener: ChangeNumberItemsListener
    ):
RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder (val binding: ViewholderCartBinding):
    RecyclerView.ViewHolder(binding.root)

    private val managmentCart= ManagmentCart(context)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CartAdapter.ViewHolder {
        val binding= ViewholderCartBinding.inflate(LayoutInflater.from(parent.context),parent, false)
        return ViewHolder(binding)
    }


    override fun onBindViewHolder(holder: CartAdapter.ViewHolder, position: Int) {
        val item=listItemSelected[position]
        holder.binding.apply {
            titleTxt.text=item.title
            feeEachTime.text="${item.price}"
            totalEachTime.text="${Math.round(item.numberInCart*item.price)}"
            numberItemTxt.text=item.numberInCart.toString()
            Glide.with(holder.itemView.context)
                .load(item.picUrl[0])
                .into(pic)

            plusBtn.setOnClickListener {
                managmentCart.plusItem(listItemSelected,position,object : ChangeNumberItemsListener{
                    override fun onChanged() {
                        notifyDataSetChanged()
                        changeNumberItemsListener.onChanged()
                    }

                })
            }

            minusBtn.setOnClickListener {
                managmentCart.minusItem(listItemSelected,position,object : ChangeNumberItemsListener{
                    override fun onChanged() {
                        notifyDataSetChanged()
                        changeNumberItemsListener.onChanged()
                    }

                })
            }
        }
    }

    override fun getItemCount(): Int = listItemSelected.size
}
