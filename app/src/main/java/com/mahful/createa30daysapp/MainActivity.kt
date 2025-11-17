package com.mahful.createa30daysapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview


// --------------------------------------------------------------
// DATA CLASS
// --------------------------------------------------------------
data class WellnessTask(
    val day: Int,
    val title: String,
    val description: String,
    val imageRes: Int
)


// --------------------------------------------------------------
// DATA DUMMY
// (jangan lupa sediakan gambar: day1, day2, day3 di drawable)
// --------------------------------------------------------------
val wellnessTasks = listOf(
    WellnessTask(
        day = 1,
        title = "BUNGA EDELWIS",
        description = "Edelweiss is a rare alpine flower known as the “eternal flower” because it can survive harsh mountain conditions. With its soft white-yellow petals, it symbolizes purity, eternal love, and resilience. Edelweiss grows at high altitudes and is protected due to its rarity.",
        imageRes = R.drawable.edelwis
    ),
    WellnessTask(
        day = 2,
        title = "BUNGA SAKURA",
        description = "Sakura, or cherry blossoms, are delicate pink-white flowers that bloom in spring. They symbolize beauty, renewal, and the fleeting nature of life. Sakura trees create stunning scenery when in full bloom and are celebrated in many cultures, especially in Japan.",
        imageRes = R.drawable.sakura
    ),
    WellnessTask(
        day = 3,
        title = "BUNGA MAWAR",
        description = "Roses are classic, fragrant flowers known for their soft layered petals and vibrant colors. They symbolize love, passion, and elegance. As one of the most popular ornamental flowers, roses are often used in gardens, celebrations, and gifts to express deep emotions.",
        imageRes = R.drawable.mawar
    ),
    WellnessTask(
        day = 4,
        title = "BUNGA MELATI",
        description = "Jasmine is a small white flower known for its sweet, calming fragrance. It symbolizes purity, sincerity, and elegance. Often used in ceremonies, perfumes, and traditional decorations, jasmine is cherished for its simple yet timeless beauty.",
        imageRes = R.drawable.melati
    ),
    WellnessTask(
        day = 5,
        title = "BUNGA ANGGREK",
        description = "Orchids are exotic flowers known for their unique shapes, vibrant colors, and long-lasting blooms. They symbolize beauty, luxury, and strength. As one of the largest flower families, orchids are highly valued in gardens and indoor decorations for their elegant and diverse appearance.",
        imageRes = R.drawable.anggrek
    ),
    WellnessTask(
        day = 6,
        title = "BUNGA TULIP",
        description = "Tulips are elegant spring flowers with smooth, cup-shaped petals and bright colors. They symbolize love, grace, and new beginnings. Widely grown in gardens and fields, especially in the Netherlands, tulips are admired for their simple yet striking beauty.",
        imageRes = R.drawable.tulip
    ),
    WellnessTask(
        day = 7,
        title = "BUNGA MATAHARI",
        description = "Sunflowers are bright, large flowers known for their golden petals and ability to turn toward the sun. They symbolize happiness, warmth, and positivity. With their tall stems and radiant appearance, sunflowers are admired for bringing energy and cheer to any landscape.",
        imageRes = R.drawable.matahari
    ),
    WellnessTask(
        day = 8,
        title = "BUNGA LAVENDER",
        description = "Lavender is a purple flowering herb known for its soothing fragrance and calming effect. It symbolizes tranquility, purity, and healing. Often used in aromatherapy, perfumes, and decorations, lavender is cherished for both its beauty and relaxing scent.",
        imageRes = R.drawable.lavender
    ),
    WellnessTask(
        day = 9,
        title = "BUNGA DAISY",
        description = "Daisies are simple, cheerful flowers with white petals and a bright yellow center. They symbolize innocence, purity, and new beginnings. Common in gardens and fields, daisies are loved for their fresh, charming, and timeless appearance.",
        imageRes = R.drawable.daisy
    ),
    WellnessTask(
        day = 10,
        title = "BUNGA ANYELIR",
        description = "Carnations are delicate flowers with ruffled petals and a wide range of colors. They symbolize admiration, love, and gratitude. Often used in bouquets and ceremonies, carnations are cherished for their long-lasting beauty and pleasant fragrance.",
        imageRes = R.drawable.anyelir
    ),
    WellnessTask(
        day = 11,
        title = "BUNGA KAMBOJA",
        description = "Frangipani, or kamboja, is a tropical flower known for its soft, waxy petals and sweet fragrance. It symbolizes grace, devotion, and serenity. Often found in warm climates, frangipani is admired for its elegant beauty and calming scent.",
        imageRes = R.drawable.kamboja
    ),
    WellnessTask(
        day = 12,
        title = "BUNGA SERUNI",
        description = "Chrysanthemums, or seruni, are vibrant flowers with layered petals and many color varieties. They symbolize longevity, joy, and optimism. Commonly used in gardens and floral arrangements, chrysanthemums are admired for their rich colors and lasting beauty.",
        imageRes = R.drawable.seruni
    ),
    WellnessTask(
        day = 13,
        title = "BUNGA DAHLIA",
        description = "Dahlias are striking flowers with bold, layered petals arranged in intricate patterns. They symbolize elegance, creativity, and inner strength. Known for their wide range of colors and shapes, dahlias are popular in gardens and bouquets for their dramatic and vibrant appearance.",
        imageRes = R.drawable.dahlia
    ),
    WellnessTask(
        day = 14,
        title = "BUNGA TERATAI",
        description = "The lotus is a graceful water flower that rises beautifully above the pond’s surface. It symbolizes purity, enlightenment, and resilience. Known for its calm elegance, the lotus is admired for blooming clean and bright even in muddy waters.",
        imageRes = R.drawable.teratai
    ),
    WellnessTask(
        day = 15,
        title = "BUNGA PEONY",
        description = "Peonies are lush, fragrant flowers with large, soft petals that bloom in vibrant colors. They symbolize romance, prosperity, and good fortune. Loved for their full, elegant appearance, peonies are popular in gardens and bouquets alike.",
        imageRes = R.drawable.peony
    ),
    WellnessTask(
        day = 16,
        title = "BUNGA LILY",
        description = "Lilies are elegant flowers with large, trumpet-shaped petals and a sweet fragrance. They symbolize purity, renewal, and devotion. Available in many colors and varieties, lilies are widely used in gardens, ceremonies, and floral arrangements for their classic beauty.",
        imageRes = R.drawable.lili
    ),
    WellnessTask(
        day = 17,
        title = "BUNGA SEPATU",
        description = "Hibiscus, also known as the shoe flower, is a bright tropical bloom with large, colorful petals and a prominent center. It symbolizes beauty, charm, and delicate strength. Common in warm climates, hibiscus flowers are admired for their vibrant and eye-catching appearance.",
        imageRes = R.drawable.sepatu
    ),
    WellnessTask(
        day = 18,
        title = "BUNGA KERTAS",
        description = "Bougainvillea, or paper flower, is a vibrant tropical plant known for its colorful, papery bracts surrounding tiny white blooms. It symbolizes passion, liveliness, and resilience. Popular in warm climates, bougainvillea is admired for its bright, eye-catching beauty.",
        imageRes = R.drawable.kertas
    ),
    WellnessTask(
        day = 19,
        title = "BUNGA MAGNOLIA",
        description = "Magnolia is a beautiful flowering plant known for its large, elegant blossoms and sweet fragrance. Its petals are thick and silky, often appearing in shades of white, pink, or purple. Magnolias symbolize purity, dignity, and natural beauty, making them a timeless favorite in gardens and floral designs.",
        imageRes = R.drawable.magnolia
    ),
    WellnessTask(
        day = 20,
        title = "BUNGA CAMELLIA",
        description = "Camellia is a charming flowering plant known for its perfectly layered petals and glossy, dark green leaves. Blooming in shades of red, pink, and white, camellias symbolize love, admiration, and elegance. Their delicate, rose-like flowers make them a popular choice in gardens and ornamental landscapes.",
        imageRes = R.drawable.camellia
    ),
    WellnessTask(
        day = 21,
        title = "BUNGA AZALEA",
        description = "Azalea is a vibrant flowering shrub known for its abundant, colorful blooms that appear in spring. Its flowers come in shades of pink, red, white, purple, and orange, creating a striking display. Azaleas symbolize passion, elegance, and temperance. Their lush blossoms and graceful form make them a favorite in ornamental gardens.",
        imageRes = R.drawable.azalea
    ),
    WellnessTask(
        day = 22,
        title = "BUNGA HYDRANGEA",
        description = "Hydrangea is a lush flowering plant known for its large, rounded clusters of delicate blooms. The flowers come in shades of blue, pink, white, and purple, often changing color based on the soil’s acidity. Hydrangeas symbolize gratitude, grace, and heartfelt emotions. Their full, elegant blossoms make them popular in gardens and floral arrangements.",
        imageRes = R.drawable.hydrangea
    ),
    WellnessTask(
        day = 23,
        title = "BUNGA POPPY",
        description = "Poppy is a delicate flowering plant known for its bright, papery petals and striking black center. Commonly found in shades of red, orange, pink, and white, poppies symbolize remembrance, peace, and consolation. Their lightweight blooms and graceful form make them a captivating sight in fields and gardens.",
        imageRes = R.drawable.poppy
    ),
    WellnessTask(
        day = 24,
        title = "BUNGA FREESIA",
        description = "Freesia is a fragrant flowering plant known for its graceful, trumpet-shaped blooms that grow along a single arching stem. Available in vibrant shades of yellow, white, pink, red, and purple, freesias symbolize purity, friendship, and trust. Their sweet scent and elegant form make them a popular choice in bouquets and floral arrangements.",
        imageRes = R.drawable.fressia
    ),
    WellnessTask(
        day = 25,
        title = "BUNGA GLADIOL",
        description = "Gladiolus is a tall, striking flowering plant known for its long spikes lined with funnel-shaped blooms. Available in a wide range of colors—such as red, pink, yellow, white, and purple—gladiolus symbolizes strength, honor, and remembrance. Its bold and elegant form makes it a standout in gardens and floral arrangements.",
        imageRes = R.drawable.gladiol
    ),
    WellnessTask(
        day = 26,
        title = "BUNGA IRIS",
        description = "Iris is an elegant flowering plant known for its unique, ruffled petals and vibrant colors, often appearing in shades of purple, blue, yellow, and white. Named after the Greek goddess of the rainbow, irises symbolize hope, wisdom, and courage. Their striking beauty and distinctive form make them a beloved feature in gardens and floral designs.",
        imageRes = R.drawable.iris
    ),
    WellnessTask(
        day = 27,
        title = "BUNGA MELATI BELANDA",
        description = "Dutch Jasmine is a charming flowering vine known for its small, star-shaped white blossoms and gentle fragrance. The plant grows vigorously and is often used as an ornamental climber in gardens. Symbolizing purity and simplicity, Dutch Jasmine adds a soft, elegant touch to any landscape with its delicate flowers and lush green foliage.",
        imageRes = R.drawable.mawar
    ),
    WellnessTask(
        day = 28,
        title = "BUNGA MARIGOLD",
        description = "Marigold is a bright, cheerful flowering plant known for its vibrant orange and yellow blooms. With its soft, ruffled petals and strong, earthy scent, marigold symbolizes warmth, creativity, and positive energy. Often used in gardens and ceremonies, its bold colors make it a standout flower in any setting.",
        imageRes = R.drawable.marigold
    ),
    WellnessTask(
        day = 29,
        title = "BUNGA FORGET ME NOT",
        description = "Forget-me-not is a delicate flowering plant known for its tiny, sky-blue petals and bright yellow centers. Despite their small size, these blooms carry a deep meaning—symbolizing remembrance, loyalty, and enduring love. Their soft, charming appearance makes them a sentimental favorite in gardens and bouquets.",
        imageRes = R.drawable.fmn
    ),
    WellnessTask(
        day = 30,
        title = "BUNGA GERANIUM",
        description = "Geranium is an ornamental flower known for its bright, vibrant petals and subtle fragrance. The plant has uniquely scented leaves and grows in neat clusters. Its colors range from red and pink to purple and white, making it a popular choice for gardens and hanging pots. Geraniums are also heat-tolerant and easy to care for, perfect for beginners.",
        imageRes = R.drawable.geranium
    )
)


// --------------------------------------------------------------
// ITEM CARD + ANIMASI HOVER-LIKE
// --------------------------------------------------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WellnessItem(task: WellnessTask) {
    var expanded by remember { mutableStateOf(false) }
    var isPressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.03f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
    )

    val elevation by animateDpAsState(
        targetValue = if (isPressed) 10.dp else 2.dp
    )

    Card(
        modifier = Modifier
            .padding(12.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        tryAwaitRelease()
                        isPressed = false
                        expanded = !expanded
                    }
                )
            }
            .animateContentSize(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Day ${task.day}",
                style = MaterialTheme.typography.labelLarge
            )

            Text(
                text = task.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Image(
                painter = painterResource(task.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}


// --------------------------------------------------------------
// LIST
// --------------------------------------------------------------
@Composable
fun WellnessList() {
    LazyColumn {
        items(wellnessTasks) { task ->
            WellnessItem(task)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WellnessPreview() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = "30 Days Of Wellness",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(16.dp))

                WellnessList()
            }
        }
    }
}


// --------------------------------------------------------------
// MAIN ACTIVITY
// --------------------------------------------------------------
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        Text(
                            text = "30 Days Of Wellness",
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        WellnessList()
                    }
                }
            }
        }
    }
}
