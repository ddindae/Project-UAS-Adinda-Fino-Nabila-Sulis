package com.example.project260.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.project260.domain.CategoryModel
import com.example.project260.domain.ItemsModel
import com.example.project260.domain.SliderModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.Query
import com.google.firebase.database.ValueEventListener

class MainViewModel: ViewModel() {
    private val firebaseDatabase= FirebaseDatabase.getInstance()

    private val _category = MutableLiveData<List<CategoryModel>>()
    private val _banner = MutableLiveData<List<SliderModel>>()
    private val _popular= MutableLiveData<List<ItemsModel>>()
    val category: LiveData<List<CategoryModel>> = _category
    val banner: LiveData<List<SliderModel>> = _banner
    val popular: LiveData<List<ItemsModel>> =_popular
    fun loadCategory(){
        val Ref=firebaseDatabase.getReference("Category")
        Ref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val list=mutableListOf<CategoryModel>()
                for (child in snapshot.children){
                    val model=child.getValue(CategoryModel::class.java)
                    if (model != null) {
                        list.add(model)
                    }
                }
                _category.value = list

            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }

    fun loadBanners(){
        val Ref=firebaseDatabase.getReference("Banner")
        Ref.addValueEventListener(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val list=mutableListOf<SliderModel>()
                for (child in snapshot.children){
                    val model=child.getValue(SliderModel::class.java)
                    if (model != null) {
                        list.add(model)
                    }
                }
                _banner.value = list

            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }

    fun  loadPopular() {
        val ref=firebaseDatabase.getReference("Items")
        val query: Query=ref.orderByChild("showRecommended").equalTo(true)
        query.addListenerForSingleValueEvent(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists=mutableListOf<ItemsModel>()
                for (childSnaphshot in snapshot.children){
                    val list=childSnaphshot.getValue(ItemsModel:: class.java)
                    if (list!=null){
                        lists.add(list)
                    }
                }
                _popular.value=lists
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }
    fun  loadFiltered(id: String) {
        val ref=firebaseDatabase.getReference("Items")
        val query: Query=ref.orderByChild("categoryId").equalTo(id)
        query.addListenerForSingleValueEvent(object : ValueEventListener{
            override fun onDataChange(snapshot: DataSnapshot) {
                val lists=mutableListOf<ItemsModel>()
                for (childSnaphshot in snapshot.children){
                    val list=childSnaphshot.getValue(ItemsModel:: class.java)
                    if (list!=null){
                        lists.add(list)
                    }
                }
                _popular.value=lists
            }

            override fun onCancelled(error: DatabaseError) {
                TODO("Not yet implemented")
            }

        })
    }
}