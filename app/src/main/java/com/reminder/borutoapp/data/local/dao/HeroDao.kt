package com.reminder.borutoapp.data.local.dao

import androidx.room.Query
import com.reminder.borutoapp.domain.model.Hero
import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy

@Dao
interface HeroDao {
    @Query("SELECT * FROM hero_table ORDER BY id ASC")
    fun getAllHeroes():PagingSource<Int, Hero>

    @Query("SELECT * FROM hero_table WHERE id=:heroId")
    fun getSelectedHero(heroId:Int):Hero

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addHeroes(heroes:List<Hero>)

    @Query("DELETE FROM hero_table")
    suspend fun deleteAllHeroes()

    @Query("DELETE FROM hero_table WHERE id IN (:heroes)")
    suspend fun deleteHeroes(heroes:List<Hero>)

}