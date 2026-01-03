package com.tata.responsi

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.tata.responsi.databinding.FragmentHomeBinding

class HomeFragment : Fragment(), RestaurantListAdapter.OnRestaurantClick {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPref = requireActivity().getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
        binding.tvUsername.text = sharedPref.getString("username", "Pengguna")

        binding.recyclerViewRestaurant.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewRestaurant.adapter = RestaurantListAdapter(dummyRestaurants(), this)
    }

    override fun onClick(restaurant: RestaurantModel) {
        val intent = Intent(requireContext(), RestaurantMenuActivity::class.java).apply {
            putExtra("RestaurantModel", restaurant)
        }
        startActivity(intent)
    }

    private fun dummyRestaurants(): List<RestaurantModel> {

        val hours = Hours(
            "08-21","08-21","08-21",
            "08-21","08-21","08-22","08-22"
        )

        return listOf(
            RestaurantModel(
                "Warung Bu Tini",
                "Warung enak dan murah.",
                "https://images.unsplash.com/photo-1555396273-367ea4eb4db5",
                hours,
                mutableListOf(
                    MenuModel(
                        "Nasi Goreng",
                        15000,
                        "https://images.unsplash.com/photo-1647093953000-9065ed6f85ef?q=80&w=1035&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    ),
                    MenuModel(
                        "Ayam Geprek",
                        18000,
                        "https://images.unsplash.com/photo-1696340034876-6245523babfa?w=1000&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8YXlhbSUyMGdlcHJla3xlbnwwfHwwfHx8MA%3D%3D"
                    ),
                    MenuModel(
                        "Tempe Goreng",
                        5000,
                        "https://media.istockphoto.com/id/2203422388/photo/delicious-tempe-goreng-or-fried-tempeh-on-a-plate-food-menu-top-view.webp?a=1&b=1&s=612x612&w=0&k=20&c=usDl9rsu8ZbylTzni24qcT1b7Q47YxKxkdOPBCps8kY="
                    ),
                    MenuModel(
                        "Sate Usus",
                        8000,
                        "https://media.istockphoto.com/id/2217482329/id/foto/sate-usus-ayam.jpg?s=612x612&w=is&k=20&c=r0MOFZZU-xMxGfznw9KLJRL4yHlAw-qLJVgd_QKTmMA="
                    ),
                    MenuModel(
                        "Es Teh",
                        4000,
                        "https://images.unsplash.com/photo-1556679343-c7306c1976bc?q=80&w=1064&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    ),
                    MenuModel(
                        "Es Jeruk",
                        5000,
                        "https://images.unsplash.com/photo-1600271886742-f049cd451bba?q=80&w=987&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    )
                ),
                5000.0
            ),

            RestaurantModel(
                "Angkringan Pak Joko",
                "Spesial angkringan",
                "https://images.unsplash.com/photo-1645452248163-476adff8ea73?q=80&w=1074&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D",
                hours,
                mutableListOf(
                    MenuModel(
                        "Nasi Kucing",
                        5000,
                        "https://images.unsplash.com/photo-1702544123324-f5eabe120663?q=80&w=1170&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    ),
                    MenuModel(
                        "Sate Ati",
                        7000,
                        "https://media.istockphoto.com/id/2105701813/id/foto/sate-usus-atau-sate-usus-chiken-dan-sate-hati-atau-sate-hati.jpg?s=612x612&w=is&k=20&c=rDxNBYS8qkxqlKzmJNRe1a5C704ID-kQ-gTIZoRmdyI="
                    ),
                    MenuModel(
                        "Bakwan",
                        3000,
                        "https://media.istockphoto.com/id/2252819547/id/foto/martabak-shanghai-adalah-camilan-tradisional-populer-dari-palembang-indonesia-yang-terkenal.jpg?s=612x612&w=is&k=20&c=luxVsOr7-rZWABKK96edwScgpJaZbgiX3fAXOW8rmrU="
                    ),
                    MenuModel(
                        "Tahu Isi",
                        4000,
                        "https://media.istockphoto.com/id/2252035086/id/foto/gorengan-makanan-indonesia-bakwan-atau-bala-bala-tahu-tahu-isi-dan-tempe.jpg?s=612x612&w=is&k=20&c=l6AKPxZs02yC3USOF8Q9Fgh4rPu5dMeA61rT-Bxz9Mk="
                    ),
                    MenuModel(
                        "Wedang Jahe",
                        6000,
                        "https://media.istockphoto.com/id/2187800624/id/foto/teh-jahe-dengan-lemon.jpg?s=612x612&w=is&k=20&c=J9BKkAbqegHfkg2ovx1okBwHef_5kKj_jX3OVQNmiNo="
                    ),
                    MenuModel(
                        "Teh Panas",
                        3000,
                        "https://images.unsplash.com/photo-1635217217664-578a7e17218f?q=80&w=1074&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    )
                ),
                3000.0
            ),

            RestaurantModel(
                "Kedai Sambal Setan",
                "Request level pedas.",
                "https://images.unsplash.com/photo-1600891964599-f61ba0e24092",
                hours,
                mutableListOf(
                    MenuModel(
                        "Ayam Pedas",
                        20000,
                        "https://plus.unsplash.com/premium_photo-1664391997303-dab867f07ad4?q=80&w=1028&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    ),
                    MenuModel(
                        "Lele Goreng",
                        15000,
                        "https://media.istockphoto.com/id/1390443593/id/foto/lele-goreng-sambal-bawang-atau-lele-goreng-adalah-makanan-kuliner-tradisional-indonesia-lele.jpg?s=612x612&w=is&k=20&c=UXuOY2L-hqJ11Vh7IV6toZLDeO-pl5J0wafnWrWC4Z0="
                    ),
                    MenuModel(
                        "Terong Balado",
                        7000,
                        "https://media.istockphoto.com/id/1405173336/id/foto/sambal-terong-atau-saus-terong-adalah-makanan-tradisional-indonesia-sambal-terbuat-dari-cabai.jpg?s=612x612&w=is&k=20&c=VrdKjSudOKXXAaZx8vMOuT21fcPKSRdS6tpzF49XYf4="
                    ),
                    MenuModel(
                        "Tempe Penyet",
                        6000,
                        "https://media.istockphoto.com/id/1310586110/id/foto/tempe-dan-sambal.jpg?s=612x612&w=is&k=20&c=G2A59RExmGbNKc0RwTLRGNa6EcRw4mYdcf55jgQn0qE="
                    ),
                    MenuModel(
                        "Es Milo",
                        6000,
                        "https://media.istockphoto.com/id/1903947652/id/foto/es-kepal-milo-makanan-penutup-lokal-dari-malaysia-dan-indonesia-yang-terbuat-dari-es-abon.jpg?s=612x612&w=is&k=20&c=Xrp5K0xt-5MNZMoUnbN8KzlyyEg7lWb1dRxJs2YpiSc="
                    ),
                    MenuModel(
                        "Es Lemon",
                        5000,
                        "https://plus.unsplash.com/premium_photo-1669807973429-8ed3f63682eb?q=80&w=987&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    )
                ),
                4000.0
            ),

            RestaurantModel(
                "Warkop Nusantara",
                "Warmindo.",
                "https://images.unsplash.com/photo-1552566626-52f8b828add9",
                hours,
                mutableListOf(
                    MenuModel(
                        "Indomie Goreng",
                        8000,
                        "https://images.unsplash.com/photo-1645696329525-8ec3bee460a9?q=80&w=1029&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    ),
                    MenuModel(
                        "Indomie Kuah",
                        8000,
                        "https://media.istockphoto.com/id/1303924286/id/foto/salad-sayuran-mentah-sunda-dengan-saus-kacang.jpg?s=612x612&w=is&k=20&c=kKKG1AgAPltMhamnQtdru1DRfwwZRlsAyBj5kTN59C8="
                    ),
                    MenuModel(
                        "Roti Bakar",
                        10000,
                        "https://images.unsplash.com/photo-1748468863720-8b7345b1b29d?q=80&w=987&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    ),
                    MenuModel(
                        "Pisang Goreng",
                        7000,
                        "https://images.unsplash.com/photo-1762941904142-9d91ca413e66?q=80&w=1035&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    ),
                    MenuModel(
                        "Kopi Hitam",
                        5000,
                        "https://images.unsplash.com/photo-1610889556528-9a770e32642f?q=80&w=1015&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                    ),
                    MenuModel(
                        "Teh Manis",
                        4000,
                        "https://media.istockphoto.com/id/1497780826/id/foto/segelas-es-teh.jpg?s=612x612&w=is&k=20&c=ZuA0VMlXYg29LE9dz0epUKnIFK6XjM-o4KWgsnqKT_8="
                    )
                ),
                2000.0
            )
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
