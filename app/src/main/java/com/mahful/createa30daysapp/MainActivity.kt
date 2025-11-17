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
        title = "ANGKAT BESI",
        description = "Weightlifting is a strength-based sport in which athletes lift a weighted barbell in two main movements: the snatch and the clean and jerk. This sport requires a combination of power, technique, balance, and flexibility. Competitors are grouped by weight class, and the goal is to lift the maximum weight possible. Weightlifting is also an Olympic sport and is known for building full-body strength and explosive power.",
        imageRes = R.drawable.angkatbesi
    ),
    WellnessTask(
        day = 2,
        title = "ATLETIK LATI",
        description = "Running in athletics is a competitive sport that focuses on speed, endurance, and technique. It includes various events such as sprints, middle-distance, and long-distance races. Athletes compete on a track, aiming to finish the set distance in the fastest time. Running requires strong physical conditioning, proper form, and strategic pacing. It is one of the core events in athletics and is featured in major international competitions like the Olympics.",
        imageRes = R.drawable.atletiklari
    ),
    WellnessTask(
        day = 3,
        title = "BALAP MOTOR",
        description = "Motorcycle racing is a high-speed motorsport in which riders compete on motorcycles over a set track or course. The sport requires excellent control, fast reflexes, and strong technical skills to handle sharp turns and high speeds. Races can take place on paved circuits (road racing), dirt tracks (motocross), or off-road routes. Motorcycle racing is known for its excitement, precision, and intense competition.",
        imageRes = R.drawable.balapmotor
    ),
    WellnessTask(
        day = 4,
        title = "BASEBALL",
        description = "Baseball is a team sport played between two teams of nine players. The game involves hitting a pitched ball with a bat and running around four bases to score points called runs. One team plays offense by batting, while the other team plays defense by pitching and fielding the ball. Baseball requires skill, strategy, speed, and coordination. It is especially popular in countries like the United States, Japan, and South Korea.",
        imageRes = R.drawable.baseball
    ),
    WellnessTask(
        day = 5,
        title = "BASKET 3X3",
        description = "3x3 basketball is a fast-paced variation of basketball played by two teams of three players on a half-court. The game emphasizes speed, teamwork, and quick decision-making. Points are scored by shooting inside the arc (1 point) or beyond the arc (2 points). Matches are short and intense, making 3x3 basketball exciting to watch and play. It is officially recognized as an Olympic sport.",
        imageRes = R.drawable.basket3x3
    ),
    WellnessTask(
        day = 6,
        title = "BERSEPEDA",
        description = "Cycling is a sport that involves riding a bicycle over various distances and terrains. It can take place on roads, tracks, or off-road trails. The sport requires endurance, speed, balance, and strong leg power. Cycling includes different disciplines such as road racing, track cycling, mountain biking, and BMX. It is popular worldwide for both competition and fitness.",
        imageRes = R.drawable.bersepeda
    ),
    WellnessTask(
        day = 7,
        title = "BOLA BASKET",
        description = "Basketball is a team sport played between two teams of five players each. The objective is to score points by shooting a ball through the opponent’s hoop while defending your own. The game requires skills like dribbling, passing, shooting, teamwork, and agility. Basketball is played indoors or outdoors and is popular worldwide, including in the Olympics and professional leagues like the NBA.",
        imageRes = R.drawable.bolabasket
    ),
    WellnessTask(
        day = 8,
        title = "BOLA VOLI",
        description = "Volleyball is a team sport played by two teams, usually with six players each, separated by a net. The objective is to send the ball over the net and make it touch the opponent’s court while preventing the ball from touching your own. The game requires skills like serving, passing, setting, spiking, and blocking, as well as teamwork and agility. Volleyball is played both indoors and on the beach (beach volleyball) and is an Olympic sport.",
        imageRes = R.drawable.bolavoli
    ),
    WellnessTask(
        day = 9,
        title = "BULU TANGKIS",
        description = "Badminton is a racket sport played by either two players (singles) or four players (doubles). The objective is to hit a shuttlecock over the net so that it lands in the opponent’s court, while preventing it from landing in your own court. The game requires speed, agility, precision, and quick reflexes. Badminton is played both recreationally and competitively, and it is an Olympic sport.",
        imageRes = R.drawable.bulutangkis
    ),
    WellnessTask(
        day = 10,
        title = "DAYUNG",
        description = "Rowing is a water sport in which athletes propel a boat using oars. It can be done individually or in teams, with races held over set distances on rivers, lakes, or artificial courses. Rowing requires strength, endurance, coordination, and teamwork. It is both a competitive and recreational sport and is featured in the Olympic Games.",
        imageRes = R.drawable.dayung
    ),
    WellnessTask(
        day = 11,
        title = "FUTSAL",
        description = "Futsal is a fast-paced indoor version of soccer, played by two teams of five players each, including a goalkeeper. The game is played on a smaller, hard court with a smaller, low-bounce ball. Futsal emphasizes quick passing, ball control, agility, and teamwork. It is popular worldwide and is often used to develop skills for outdoor soccer.",
        imageRes = R.drawable.futsal
    ),
    WellnessTask(
        day = 12,
        title = "GULAT",
        description = "Wrestling is a combat sport in which two competitors try to gain control over each other using holds, throws, and grappling techniques. The objective is to pin the opponent or score points through various moves. Wrestling requires strength, technique, agility, and endurance. It is a traditional sport practiced worldwide and is also an Olympic sport.",
        imageRes = R.drawable.gulat
    ),
    WellnessTask(
        day = 13,
        title = "GYMNASTICS",
        description = "Gymnastics is a sport that involves performing exercises requiring strength, flexibility, balance, and coordination. It includes events such as floor exercises, vault, uneven bars, and balance beam for artistic gymnastics, as well as rhythmic and acrobatic gymnastics. Gymnasts are judged on their skill, precision, and artistic performance. It is an Olympic sport and promotes overall physical fitness.",
        imageRes = R.drawable.gymnastics
    ),
    WellnessTask(
        day = 14,
        title = "KARATE",
        description = "Karate is a martial art and combat sport that focuses on striking techniques such as punches, kicks, knee strikes, and elbow strikes. It emphasizes discipline, self-control, agility, and precision. Karate practitioners, called karatekas, also learn defensive techniques and kata (pre-arranged forms). Karate is practiced worldwide for self-defense, fitness, and competition, and it is included in the Olympic Games.",
        imageRes = R.drawable.karate
    ),
    WellnessTask(
        day = 15,
        title = "LEMPAR CAKRAM",
        description = "Discus throw is a track and field event in which athletes throw a heavy, flat, circular disc as far as possible. The throw requires a combination of strength, technique, balance, and coordination. Competitors spin in a circle to gain momentum before releasing the discus. It is an Olympic sport and is part of athletics competitions worldwide.",
        imageRes = R.drawable.lemparcakram
    ),
    WellnessTask(
        day = 16,
        title = "LEMPAR LEMBING",
        description = "Javelin throw is a track and field event where athletes throw a long, spear-like implement called a javelin as far as possible. The throw requires strength, speed, technique, and coordination. Competitors run within a designated runway to gain momentum before releasing the javelin. It is an Olympic sport and is part of athletics competitions worldwide.",
        imageRes = R.drawable.lemparlembing
    ),
    WellnessTask(
        day = 17,
        title = "LOMPAT JAUH",
        description = "Long jump is a track and field event where athletes sprint along a runway and jump as far as possible into a sandpit from a take-off board. The event requires speed, strength, coordination, and proper jumping technique. Long jump is an Olympic sport and is a key part of athletics competitions worldwide.",
        imageRes = R.drawable.lompatjauh
    ),
    WellnessTask(
        day = 18,
        title = "LOMPAT TINGGI",
        description = "High jump is a track and field event where athletes attempt to jump over a horizontal bar at the greatest possible height without knocking it down. The event requires speed, strength, agility, and proper technique. High jump is an Olympic sport and is a key part of athletics competitions worldwide.",
        imageRes = R.drawable.lompattinggi
    ),
    WellnessTask(
        day = 19,
        title = "MENDAKI",
        description = "Mountain climbing is an outdoor sport and activity that involves ascending mountains or steep terrains. It requires physical strength, endurance, balance, and mental focus. Climbers use equipment such as ropes, harnesses, and climbing shoes to ensure safety while navigating rocks and cliffs. Mountain climbing can be recreational, adventurous, or competitive and is practiced worldwide.",
        imageRes = R.drawable.mendaki
    ),
    WellnessTask(
        day = 20,
        title = "PANAHAN",
        description = "Archery is a sport in which athletes use a bow to shoot arrows at a target, aiming for accuracy and precision. The goal is to hit the center of the target to score the highest points. Archery requires focus, steady hands, concentration, and control. It is practiced both recreationally and competitively and is also an Olympic sport.",
        imageRes = R.drawable.panahan
    ),
    WellnessTask(
        day = 21,
        title = "PENCAK SILAT",
        description = "Pencak Silat is a traditional Indonesian martial art that combines self-defense techniques, strikes, kicks, throws, and joint locks. It emphasizes agility, balance, discipline, and mental focus. Practitioners, called silat athletes, also perform artistic forms called jurus. Pencak Silat is practiced both for competition and cultural performance and is recognized in international martial arts tournaments.",
        imageRes = R.drawable.pencaksilat
    ),
    WellnessTask(
        day = 22,
        title = "RENANG",
        description = "Swimming is a water sport in which athletes move through water using various strokes such as freestyle, breaststroke, backstroke, and butterfly. It requires strength, endurance, coordination, and proper technique. Swimming is practiced for recreation, fitness, and competition and is an Olympic sport featured in races of different distances.",
        imageRes = R.drawable.renang
    ),
    WellnessTask(
        day = 23,
        title = "RUGBY",
        description = "Rugby is a team sport played by two teams trying to carry, pass, or kick an oval ball to score points by touching it down in the opponent’s goal area or kicking it through goalposts. The game requires strength, speed, teamwork, and strategy. Rugby has several variations, including rugby union and rugby league, and is played internationally, including in the Rugby World Cup.",
        imageRes = R.drawable.rugby
    ),
    WellnessTask(
        day = 24,
        title = "SELANCAR",
        description = "Surfing is a water sport in which athletes ride on the face of moving waves using a surfboard. It requires balance, strength, agility, and the ability to read the waves. Surfing can be practiced for recreation, fitness, or competition and is popular in coastal areas around the world. It is also an Olympic sport.",
        imageRes = R.drawable.selancar
    ),
    WellnessTask(
        day = 25,
        title = "SEPAK BOLA",
        description = "Soccer, also known as football, is a team sport played by two teams of eleven players each. The objective is to score goals by kicking a ball into the opponent’s net while defending your own. Soccer requires skills such as passing, dribbling, shooting, teamwork, and stamina. It is the most popular sport worldwide and is featured in competitions like the FIFA World Cup and the Olympics.",
        imageRes = R.drawable.sepakbola
    ),
    WellnessTask(
        day = 26,
        title = "SKATEBOARD",
        description = "Skateboarding is a sport in which athletes ride and perform tricks on a skateboard. It requires balance, agility, coordination, and creativity. Skateboarding can be practiced on streets, skate parks, or ramps and includes tricks like ollies, flips, and grinds. It is both a recreational activity and a competitive sport, and it is now included in the Olympic Games.",
        imageRes = R.drawable.skateboard
    ),
    WellnessTask(
        day = 27,
        title = "TAEKWONDO",
        description = "Taekwondo is a Korean martial art and combat sport that focuses on high, fast kicks, punches, and defensive techniques. It emphasizes discipline, agility, strength, and precision. Taekwondo practitioners, called taekwondoin, also perform forms called poomsae to demonstrate technique and control. It is practiced worldwide for self-defense, fitness, and competition, and it is an Olympic sport.",
        imageRes = R.drawable.taekwondo
    ),
    WellnessTask(
        day = 28,
        title = "TENIS",
        description = "Tennis is a racket sport played either between two players (singles) or two teams of two players each (doubles). The objective is to hit a ball over a net into the opponent’s court so that they cannot return it. Tennis requires agility, speed, coordination, and strategy. It is played on different surfaces like grass, clay, or hard courts and is featured in major tournaments such as Wimbledon and the Olympics.",
        imageRes = R.drawable.tenis
    ),
    WellnessTask(
        day = 29,
        title = "TENIS MEJA",
        description = "Table tennis, also known as ping pong, is a sport played by two players (singles) or four players (doubles). The game involves hitting a lightweight ball back and forth across a table using small paddles, aiming to make the opponent miss the ball. Table tennis requires quick reflexes, agility, precision, and hand-eye coordination. It is played recreationally and competitively and is also an Olympic sport.",
        imageRes = R.drawable.tenismeja
    ),
    WellnessTask(
        day = 30,
        title = "TINJU",
        description = "Boxing is a combat sport in which two athletes fight using their fists while wearing gloves. The objective is to score points by landing punches on the opponent or to win by knockout. Boxing requires strength, speed, agility, endurance, and strategy. It is practiced worldwide and is an Olympic sport.",
        imageRes = R.drawable.tinju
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
