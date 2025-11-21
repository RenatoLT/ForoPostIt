package com.example.foro.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.foro.dao.CommentDao
import com.example.foro.dao.PostDao
import com.example.foro.dao.PostVoteDao
import com.example.foro.dao.UserDao
import com.example.foro.model.Comment
import com.example.foro.model.Post
import com.example.foro.model.PostVote
import com.example.foro.model.User
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [User::class, Post::class, Comment::class, PostVote::class],
    version = 10,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun postDao(): PostDao
    abstract fun commentDao(): CommentDao
    abstract fun postVoteDao(): PostVoteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "foro_database"
                )
                    .addCallback(DatabaseCallback())
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateDatabase(database)
                    }
                }
            }
        }

        private suspend fun populateDatabase(database: AppDatabase) {
            val userDao = database.userDao()
            val postDao = database.postDao()
            val commentDao = database.commentDao()
            val postVoteDao = database.postVoteDao()



            // Usuarios de ejemplo
            val users = listOf(
                User(username = "admin", email = "admin@foro.com", password = "1234", isA = true),
                User(username = "renato", email = "renato@foro.com", password = "1234", isA = false),
                User(username = "ana", email = "ana@foro.com", password = "1234", isA = false),
                User(username = "pablo", email = "pablo@foro.com", password = "1234", isA = false),
                User(username = "maria", email = "maria@foro.com", password = "1234", isA = false),
                User(username = "jorge", email = "jorge@foro.com", password = "1234", isA = false),
                User(username = "sofia", email = "sofia@foro.com", password = "1234", isA = false),
                User(username = "diego", email = "diego@foro.com", password = "1234", isA = false),
                User(username = "valentina", email = "valentina@foro.com", password = "1234", isA = false),
                User(username = "carlos", email = "carlos@foro.com", password = "1234", isA = false),
                User(username = "isabella", email = "isabella@foro.com", password = "1234", isA = false),
                User(username = "fernando", email = "fernando@foro.com", password = "1234", isA = false),
                User(username = "camila", email = "camila@foro.com", password = "1234", isA = false),
                User(username = "andres", email = "andres@foro.com", password = "1234", isA = false),
                User(username = "laura", email = "laura@foro.com", password = "1234", isA = false),
                User(username = "martin", email = "martin@foro.com", password = "1234", isA = false)
            )
            val insertedUsers = users.map { user ->
                val id = userDao.insertUser(user)
                user.copy(id = id.toInt())
            }


            // Publicaciones iniciales
            val posts = listOf(
                Post(
                    title = "Nuevas tendencias en tecnología 2025",
                    content = "La inteligencia artificial continúa liderando el desarrollo tecnológico a nivel global. Este año se espera que surjan innovaciones en áreas como la robótica avanzada, la automatización de procesos y el aprendizaje profundo. Los principales laboratorios de investigación están trabajando en modelos que permiten mayor interacción natural entre humanos y máquinas, así como mejoras en eficiencia energética y optimización de algoritmos. Además, se proyecta un crecimiento significativo en la adopción de dispositivos inteligentes en hogares y empresas, transformando la forma en que vivimos y trabajamos. La seguridad y la ética en la IA siguen siendo temas prioritarios, y expertos recomiendan un enfoque colaborativo entre gobiernos, empresas y la sociedad civil para garantizar un desarrollo responsable. En conclusión, 2025 será un año clave para consolidar la inteligencia artificial como motor principal de la innovación y el progreso tecnológico.".trimIndent(),
                    authorId = 1,
                    topic = "Tecnología",
                    time = System.currentTimeMillis(),

                ),
                Post(title = "Nuevas tendencias en tecnología 2025",
                    content = "La inteligencia artificial continúa liderando el desarrollo tecnológico a nivel global...",
                    authorId = insertedUsers[0].id,
                    topic = "Tecnología",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Resultados de la liga nacional",
                    content = "El equipo local logra una victoria histórica frente a su rival...",
                    authorId = insertedUsers[1].id,
                    topic = "Deportes",
                    time = System.currentTimeMillis()
                ),
                Post(title = "El cambio climático y sus efectos",
                    content = "Los fenómenos extremos aumentan y es necesario tomar medidas urgentes...",
                    authorId = insertedUsers[2].id,
                    topic = "Ciencia",
                    time = System.currentTimeMillis()
                ),
                Post(title = "La importancia de la educación digital",
                    content = "Las nuevas generaciones requieren competencias tecnológicas desde temprana edad...",
                    authorId = insertedUsers[3].id,
                    topic = "Educación",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Arte contemporáneo en el siglo XXI",
                    content = "El arte moderno refleja la sociedad y sus constantes cambios...",
                    authorId = insertedUsers[4].id,
                    topic = "Arte",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Viajes y turismo sustentable",
                    content = "Explorar el mundo sin dañar el planeta es una prioridad...",
                    authorId = insertedUsers[5].id,
                    topic = "Viajes",
                    time = System.currentTimeMillis()
                ),
                Post(title = "La influencia de la música en la sociedad",
                    content = "Desde tiempos antiguos, la música ha sido un reflejo cultural...",
                    authorId = insertedUsers[6].id,
                    topic = "Cultura",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Nuevos descubrimientos en astronomía",
                    content = "Se han detectado exoplanetas con características similares a la Tierra...",
                    authorId = insertedUsers[7].id,
                    topic = "Ciencia",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Recetas saludables para la vida diaria",
                    content = "Una alimentación equilibrada mejora la calidad de vida...",
                    authorId = insertedUsers[8].id,
                    topic = "Salud",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Impacto de la inteligencia artificial en el trabajo",
                    content = "Muchos empleos se transforman con la automatización y la IA...",
                    authorId = insertedUsers[9].id,
                    topic = "Tecnología",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Deportes extremos: adrenalina pura",
                    content = "El paracaidismo y el surf extremo atraen a miles de aficionados...",
                    authorId = insertedUsers[10].id,
                    topic = "Deportes",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Fotografía y creatividad visual",
                    content = "Capturar momentos únicos requiere técnica y sensibilidad artística...",
                    authorId = insertedUsers[11].id,
                    topic = "Arte",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Robótica educativa en las escuelas",
                    content = "Aprender robótica fomenta pensamiento lógico y resolución de problemas...",
                    authorId = insertedUsers[12].id,
                    topic = "Educación",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Literatura contemporánea recomendada",
                    content = "Nuevos autores emergen con historias que reflejan la sociedad actual...",
                    authorId = insertedUsers[13].id,
                    topic = "Cultura",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Salud mental y bienestar emocional",
                    content = "La meditación y hábitos saludables ayudan a reducir estrés...",
                    authorId = insertedUsers[14].id,
                    topic = "Salud",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Innovaciones en energía renovable",
                    content = "Paneles solares y turbinas eólicas avanzan en eficiencia energética...",
                    authorId = insertedUsers[0].id,
                    topic = "Ciencia",
                    time = System.currentTimeMillis()
                ),
                Post(title = "El cine independiente y su evolución",
                    content = "Directores emergentes crean películas con visión única...",
                    authorId = insertedUsers[1].id,
                    topic = "Cultura",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Tendencias en moda urbana 2025",
                    content = "La moda refleja cultura, estilo y actitud de los jóvenes...",
                    authorId = insertedUsers[2].id,
                    topic = "Arte",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Aplicaciones móviles más populares",
                    content = "Las apps de productividad y redes sociales dominan el mercado...",
                    authorId = insertedUsers[3].id,
                    topic = "Tecnología",
                    time = System.currentTimeMillis()
                ),
                Post(title = "Desarrollo sostenible y responsabilidad social",
                    content = "Empresas implementan estrategias para reducir impacto ambiental...",
                    authorId = insertedUsers[4].id,
                    topic = "Ciencia",
                    time = System.currentTimeMillis()
                )


            )
            posts.forEach { postDao.insertPost(it) }

            val comentarios = listOf(
                Comment(userId = 1, text = "Excelente post, muy completo!", postId = 1, time = System.currentTimeMillis()),
                Comment(userId = 2, text = "Me gustó mucho la parte sobre IA.", postId = 1, time = System.currentTimeMillis()),
                Comment(userId = 3, text = "No estoy de acuerdo con algunos puntos.", postId = 2, time = System.currentTimeMillis()),
                Comment(userId = 4, text = "Buen análisis, pero falta información sobre los equipos.", postId = 2, time = System.currentTimeMillis()),
                Comment(userId = 5, text = "Muy preocupante el tema del cambio climático.", postId = 3, time = System.currentTimeMillis()),
                Comment(userId = 6, text = "Interesante perspectiva científica.", postId = 3, time = System.currentTimeMillis()),
                Comment(userId = 7, text = "La educación digital es clave para el futuro.", postId = 4, time = System.currentTimeMillis()),
                Comment(userId = 8, text = "Muy útil para docentes y estudiantes.", postId = 4, time = System.currentTimeMillis()),
                Comment(userId = 9, text = "El arte contemporáneo es fascinante.", postId = 5, time = System.currentTimeMillis()),
                Comment(userId = 10, text = "Me gustaría ver más ejemplos visuales.", postId = 5, time = System.currentTimeMillis()),
                Comment(userId = 11, text = "Viajar de forma sustentable es responsabilidad de todos.", postId = 6, time = System.currentTimeMillis()),
                Comment(userId = 12, text = "Gracias por compartir estos consejos.", postId = 6, time = System.currentTimeMillis()),
                Comment(userId = 13, text = "La música tiene un gran impacto cultural.", postId = 7, time = System.currentTimeMillis()),
                Comment(userId = 14, text = "Muy buen artículo sobre astronomía.", postId = 8, time = System.currentTimeMillis()),
                Comment(userId = 15, text = "Las recetas saludables son muy útiles.", postId = 9, time = System.currentTimeMillis()),
                Comment(userId = 16, text = "El impacto de la IA en el trabajo es real.", postId = 10, time = System.currentTimeMillis()),
                Comment(userId = 1, text = "Deportes extremos, ¡me encanta!", postId = 11, time = System.currentTimeMillis()),
                Comment(userId = 2, text = "Fotografía y creatividad son fundamentales.", postId = 12, time = System.currentTimeMillis()),
                Comment(userId = 3, text = "Robótica educativa es clave para los niños.", postId = 13, time = System.currentTimeMillis()),
                Comment(userId = 4, text = "Literatura contemporánea muy recomendable.", postId = 14, time = System.currentTimeMillis())
            )
            comentarios.forEach { commentDao.insertComment(it) }

            val random = java.util.Random()

            for (postId in 1..posts.size) { // Por cada post
                for (userId in 1..insertedUsers.size) { // Por cada usuario
                    val voteType = if (random.nextBoolean()) 1 else -1
                    postVoteDao.insertVote(
                        PostVote(
                            postId = postId,
                            userId = userId,
                            voteType = voteType
                        )
                    )
                }
            }

        }


    }
}