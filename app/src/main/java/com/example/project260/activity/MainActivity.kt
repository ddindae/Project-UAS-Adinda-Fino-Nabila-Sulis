package com.example.project260.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import com.example.project260.viewModel.MainViewModel
import com.example.project260.adapter.CategoryAdapter
import com.example.project260.adapter.PopularAdapter
import com.example.project260.adapter.SliderAdapter
import com.example.project260.databinding.ActivityMainBinding
import com.example.project260.domain.SliderModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel = MainViewModel()



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        window.setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )

        initCategory()
        initBanner()
        initPopular()
        initBottomMenu()

    }

    private fun initBottomMenu() {
        binding.bottomBtn3.setOnClickListener {
            startActivity(Intent(this@MainActivity, CartActivity::class.java))
        }
    }

    private fun initPopular() {
        binding.apply {
            progressBarBanner.visibility=View.VISIBLE
            viewModel.popular.observe(this@MainActivity, Observer{
            viewPopular.layoutManager= LinearLayoutManager(this@MainActivity,
                LinearLayoutManager.HORIZONTAL, false
            )
                viewPopular.adapter= PopularAdapter(it)
                progressBarPopular.visibility= View.GONE
        })

    }
        viewModel.loadPopular()
    }

    private fun initBanner() {
        binding.progressBarBanner.visibility = View.VISIBLE
        viewModel.banner.observe(this, Observer {

            binding.progressBarBanner.visibility = View.GONE
            banners(it)
        })
        viewModel.loadBanners()

    }

    private fun initCategory() {
    binding.progressBarCategory.visibility = View.VISIBLE
        viewModel.category.observe(this, Observer{
            binding.progressBarCategory.visibility = View.GONE
            binding.viewCategory.adapter = CategoryAdapter(it)
            binding.viewCategory.layoutManager =
                LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL, false)
        })
        viewModel.loadCategory()
    }

    private fun banners(image: List<SliderModel>){
        binding.apply {
            viewPager2.adapter= SliderAdapter(image, viewPager2)
            viewPager2.clipToPadding=false
            viewPager2.clipChildren=false
            viewPager2.offscreenPageLimit=2
            viewPager2.getChildAt(0).overScrollMode= View.OVER_SCROLL_NEVER

            val compositePageTransformer = CompositePageTransformer().apply  {
                addTransformer (MarginPageTransformer(40))
            }
                viewPager2.setPageTransformer (compositePageTransformer)

            if (image.size>1){
                dotIndicator.visibility= View.VISIBLE
                dotIndicator.attachTo(viewPager2)
            }
        }
    }
}