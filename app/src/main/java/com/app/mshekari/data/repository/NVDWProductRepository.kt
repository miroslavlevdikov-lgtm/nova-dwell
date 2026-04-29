package com.app.mshekari.data.repository

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val category: String,
    val specifications: List<Pair<String, String>>
)

class NVDWProductRepository {

    fun getProducts(): List<Product> = products

    fun getProductById(id: Int): Product? = products.find { it.id == id }

    fun getCategories(): List<String> = products.map { it.category }.distinct()

    fun getProductsByCategory(category: String): List<Product> {
        return if (category == "All") products else products.filter { it.category == category }
    }

    private val products =
        listOf(
            Product(
                1,
                "ClimaPro French Door Fridge",
                "Dual-zone climate control with built-in water dispenser.",
                1099.99,
                "https://images.unsplash.com/photo-1571175443880-49e1d25b2bc5?auto=format&fit=crop&q=80&w=800",
                "Home Comfort",
                listOf("Capacity" to "620L", "Energy" to "A+++")
            ),
            Product(
                2,
                "AquaPure Steam Washer",
                "Steam-refresh cycle kills bacteria without chemicals.",
                749.99,
                "https://images.unsplash.com/photo-1626806787461-102c1bfaaea1?auto=format&fit=crop&q=80&w=800",
                "Home Comfort",
                listOf("Capacity" to "9KG", "Spin Speed" to "1400 RPM")
            ),
            Product(
                3,
                "SilkDry Heat Pump Dryer",
                "Heat pump technology cuts energy use by 50% vs condenser.",
                629.99,
                "https://images.unsplash.com/photo-1585771724684-38269d6639fd?auto=format&fit=crop&q=80&w=800",
                "Home Comfort",
                listOf("Capacity" to "8KG", "Energy" to "A+++")
            ),
            Product(
                4,
                "ZenAir Split System AC",
                "Ultra-quiet inverter with self-cleaning filter technology.",
                1249.99,
                "https://images.unsplash.com/photo-1558002038-1055907df827?auto=format&fit=crop&q=80&w=800",
                "Home Comfort",
                listOf("Cooling" to "3.5kW", "Noise" to "19dB")
            ),
            Product(
                5,
                "BrewMaster Pour-Over Station",
                "Temperature-precise pour-over with integrated conical burr grinder.",
                219.99,
                "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?auto=format&fit=crop&q=80&w=800",
                "Culinary Studio",
                listOf("Temp Control" to "±0.5°C", "Grinder" to "Conical Burr")
            ),
            Product(
                6,
                "ChefVent 7-in-1 Air Fryer Oven",
                "Air fry, roast, bake, dehydrate, and grill in one compact unit.",
                189.99,
                "https://images.unsplash.com/photo-1556909211-36987daf7b4d?auto=format&fit=crop&q=80&w=800",
                "Culinary Studio",
                listOf("Capacity" to "25L", "Functions" to "7")
            ),
            Product(
                7,
                "SmoothPeak NutraBender",
                "Crush ice, nuts, and fibrous greens effortlessly.",
                159.99,
                "https://images.unsplash.com/photo-1570222094114-d054a817e56b?auto=format&fit=crop&q=80&w=800",
                "Culinary Studio",
                listOf("Power" to "1200W", "Jar" to "2L BPA-Free")
            ),
            Product(
                8,
                "PastaCraft Stand Mixer",
                "Includes dough hook, whisk, and flat beater attachments.",
                279.99,
                "https://images.unsplash.com/photo-1574269909862-7e1d70bb8078?auto=format&fit=crop&q=80&w=800",
                "Culinary Studio",
                listOf("Bowl" to "6.5L", "Speeds" to "10")
            ),
            Product(
                9,
                "SliceElite Bread Machine",
                "20 programs including sourdough, brioche, and jam modes.",
                149.99,
                "https://images.unsplash.com/photo-1509440159596-0249088772ff?auto=format&fit=crop&q=80&w=800",
                "Culinary Studio",
                listOf("Programmes" to "20", "Loaf Sizes" to "3")
            ),
            Product(
                10,
                "SwiftPath Cordless Vacuum",
                "60-min runtime, flex-reach head slides under furniture.",
                229.99,
                "https://images.unsplash.com/photo-1518364538800-6bae3c2ea0f2?auto=format&fit=crop&q=80&w=800",
                "Fresh Living",
                listOf("Runtime" to "60 min", "Suction" to "150AW")
            ),
            Product(
                11,
                "ClearBreeze Air Purifier 500",
                "Covers 80 sqm. Dual H14 HEPA and UV-C steriliser.",
                259.99,
                "https://images.unsplash.com/photo-1544161513-0179fe746fd5?auto=format&fit=crop&q=80&w=800",
                "Fresh Living",
                listOf("Coverage" to "80 sqm", "CADR" to "500 m³/h")
            ),
            Product(
                12,
                "MistFlow Smart Humidifier",
                "Warm and cool mist with app scheduling and aroma pad.",
                89.99,
                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?auto=format&fit=crop&q=80&w=800",
                "Fresh Living",
                listOf("Tank" to "6L", "Modes" to "Warm & Cool")
            ),
            Product(
                13,
                "NanoSteam Floor Cleaner",
                "Kills 99.9% of bacteria at 170°C steam. No detergents.",
                119.99,
                "https://images.unsplash.com/photo-1581578731548-c64695cc6952?auto=format&fit=crop&q=80&w=800",
                "Fresh Living",
                listOf("Steam Temp" to "170°C", "Tank" to "600ml")
            ),
            Product(
                14,
                "GardenPro Electric Lawn Mower",
                "Quiet brushless motor, foldable handle, 40L grass bag.",
                329.99,
                "https://images.unsplash.com/photo-1416879595882-3373a0480b5b?auto=format&fit=crop&q=80&w=800",
                "Outdoor Haven",
                listOf("Cut Width" to "36cm", "Runtime" to "50 min")
            ),
            Product(
                15,
                "TerracePro Infrared Heater",
                "Outdoor infrared warmth, weatherproof, remote-controlled.",
                279.99,
                "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?auto=format&fit=crop&q=80&w=800",
                "Outdoor Haven",
                listOf("Power" to "2000W", "Range" to "4m radius")
            ),
            Product(
                16,
                "AquaJet Pressure Washer",
                "140-bar jet, adjustable foam lance, 8m high-pressure hose.",
                199.99,
                "https://images.unsplash.com/photo-1557853197-aefb550b6fdc?auto=format&fit=crop&q=80&w=800",
                "Outdoor Haven",
                listOf("Pressure" to "140 Bar", "Flow" to "400L/h")
            ),
            Product(
                17,
                "LushGrow Smart Irrigation Kit",
                "App-scheduled watering for up to 16 independent zones.",
                149.99,
                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?auto=format&fit=crop&q=80&w=800",
                "Outdoor Haven",
                listOf("Zones" to "16", "Protocol" to "Wi-Fi + Bluetooth")
            )
        )
}
