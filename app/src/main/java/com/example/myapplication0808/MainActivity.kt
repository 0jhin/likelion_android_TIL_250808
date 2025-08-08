package com.example.myapplication0808

//import Refactoring
import android.R.attr.onClick
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication0808.ui.component.ButtonType
import com.example.myapplication0808.ui.component.CategoriesList
import com.example.myapplication0808.ui.component.DisCountProductPrices
import com.example.myapplication0808.ui.component.FooterMemuBar
import com.example.myapplication0808.ui.component.KihyaHeader
import com.example.myapplication0808.ui.component.MainLayout
import com.example.myapplication0808.ui.component.MyMap
import com.example.myapplication0808.ui.component.ProductBackground
import com.example.myapplication0808.ui.component.ProductDiscountPrice
import com.example.myapplication0808.ui.component.ProductImage
import com.example.myapplication0808.ui.component.ProductList
import com.example.myapplication0808.ui.component.ProductOriginalPrice
import com.example.myapplication0808.ui.component.ProductPreview
import com.example.myapplication0808.ui.component.ProductTitle
import com.example.myapplication0808.ui.component.ProductsMain
import com.example.myapplication0808.ui.component.Title
import com.example.myapplication0808.ui.component.shoppingcart.CartList
import com.example.myapplication0808.ui.component.shoppingcart.ShoppingCartPage
import com.example.myapplication0808.ui.component.shoppingcart.ShoppingCartTop
import com.example.myapplication0808.ui.theme.MyApplication0808Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication0808Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val selectIndex = remember { mutableStateOf(0) }
                    MainLayout(modifier = Modifier.padding(innerPadding),
                        header = { KihyaHeader(onClick = {
                            when(it) {
                                ButtonType.CART -> {selectIndex.value = 1}
                                ButtonType.MAP -> {selectIndex.value = 2}
                            }
                        }) },
                        content = {
                            when(selectIndex.value) {
                                0 -> {
                                    CategoriesList()
                                    ProductsMain("😍 고객님의 취향에 맞춘 추천", "AI가 고객님의 취향에 딱 맞는 친구들을 찾아왔어요!")
                                    ProductsMain("🥳 새로운 신상품을 소개해요!", "키햐 신상품들을 특별한 가격에 만나보세요!")
                                }
                                1 -> {
                                    ShoppingCartTop()
                                    CartList()
                                    ProductsMain("👍픽업은 기왕이면 한번에!?", "함계 주문하면 딱 좋은 친구들을 AI가 찾아왔어요!")
                                }
                                2 -> {
                                    MyMap()
                                }
                            }
                                  },
                        footer = { FooterMemuBar(
                            homeClick = {selectIndex.value = 0},
                            menuClick = {Log.d("버튼 매뉴", "매뉴")},
                            searchClick = {Log.d("버튼 검색", "검색")},
                            checkClick = {Log.d("버튼 체크", "체크")},
                            personClick = {Log.d("버튼 사람", "사람")}
                        )
                        }
                    )
                }
            }
        }
    }
}

//
//                        var countValue = remember { mutableStateOf(1) }
//                        var priceValue = remember { mutableStateOf(12930) }
//
//                        Refactoring(
//                            count = countValue.value, price = priceValue.value,
//                            onClick = {
//                                when (it) {
//                                    MyStateButton.Save -> {
//                                        Log.d("버튼 Save", "Save 버튼 눌림")
//
//                                    }
//
//                                    MyStateButton.Favorite -> {
//                                        Log.d("버튼 Favorite", "Favorite 버튼 눌림")
//                                    }
//
//                                    MyStateButton.Plus -> {
//                                        Log.d("버튼 Plus", "Plus 버튼 눌림")
//                                        countValue.value += 1
//                                        priceValue.value += 12930
//                                    }
//
//                                    MyStateButton.Minus -> {
//                                        Log.d("버튼 Minus", "Minus 버튼 눌림")
//                                        countValue.value -= 1
//                                        priceValue.value -= 12930
//                                    }
//                                }
//                            }
//                        )
