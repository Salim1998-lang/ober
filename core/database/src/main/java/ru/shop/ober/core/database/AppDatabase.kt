package ru.shop.ober.core.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import ru.shop.ober.core.common.Constants
import ru.shop.ober.core.database.dao.CartDao
import ru.shop.ober.core.database.dao.ProductDao
import ru.shop.ober.core.database.entity.CartItemEntity
import ru.shop.ober.core.database.entity.ProductEntity

@Database(
    entities = [
        ProductEntity::class,
        CartItemEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    Constants.DATABASE_NAME
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
} 