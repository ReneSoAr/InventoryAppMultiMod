package com.example.inventoryappmultimod.core.database.local.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.inventoryappmultimod.core.database.local.entity.BusinessEntity
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class BusinessDao_Impl(
  __db: RoomDatabase,
) : BusinessDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfBusinessEntity: EntityInsertAdapter<BusinessEntity>

  private val __deleteAdapterOfBusinessEntity: EntityDeleteOrUpdateAdapter<BusinessEntity>

  private val __updateAdapterOfBusinessEntity: EntityDeleteOrUpdateAdapter<BusinessEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfBusinessEntity = object : EntityInsertAdapter<BusinessEntity>() {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `businesses` (`id`,`name`,`description`,`currencySymbol`,`createdAt`,`remoteId`,`syncedAt`,`pendingSync`) VALUES (?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: BusinessEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpDescription)
        }
        statement.bindText(4, entity.currencySymbol)
        statement.bindLong(5, entity.createdAt)
        val _tmpRemoteId: String? = entity.remoteId
        if (_tmpRemoteId == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpRemoteId)
        }
        val _tmpSyncedAt: Long? = entity.syncedAt
        if (_tmpSyncedAt == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmpSyncedAt)
        }
        val _tmp: Int = if (entity.pendingSync) 1 else 0
        statement.bindLong(8, _tmp.toLong())
      }
    }
    this.__deleteAdapterOfBusinessEntity = object : EntityDeleteOrUpdateAdapter<BusinessEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `businesses` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: BusinessEntity) {
        statement.bindText(1, entity.id)
      }
    }
    this.__updateAdapterOfBusinessEntity = object : EntityDeleteOrUpdateAdapter<BusinessEntity>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `businesses` SET `id` = ?,`name` = ?,`description` = ?,`currencySymbol` = ?,`createdAt` = ?,`remoteId` = ?,`syncedAt` = ?,`pendingSync` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: BusinessEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpDescription: String? = entity.description
        if (_tmpDescription == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpDescription)
        }
        statement.bindText(4, entity.currencySymbol)
        statement.bindLong(5, entity.createdAt)
        val _tmpRemoteId: String? = entity.remoteId
        if (_tmpRemoteId == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpRemoteId)
        }
        val _tmpSyncedAt: Long? = entity.syncedAt
        if (_tmpSyncedAt == null) {
          statement.bindNull(7)
        } else {
          statement.bindLong(7, _tmpSyncedAt)
        }
        val _tmp: Int = if (entity.pendingSync) 1 else 0
        statement.bindLong(8, _tmp.toLong())
        statement.bindText(9, entity.id)
      }
    }
  }

  public override suspend fun insert(business: BusinessEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __insertAdapterOfBusinessEntity.insert(_connection, business)
  }

  public override suspend fun delete(business: BusinessEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __deleteAdapterOfBusinessEntity.handle(_connection, business)
  }

  public override suspend fun update(business: BusinessEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __updateAdapterOfBusinessEntity.handle(_connection, business)
  }

  public override fun getAll(): Flow<List<BusinessEntity>> {
    val _sql: String = "SELECT * FROM businesses ORDER BY createdAt DESC"
    return createFlow(__db, false, arrayOf("businesses")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCurrencySymbol: Int = getColumnIndexOrThrow(_stmt, "currencySymbol")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<BusinessEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: BusinessEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCurrencySymbol: String
          _tmpCurrencySymbol = _stmt.getText(_columnIndexOfCurrencySymbol)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpRemoteId: String?
          if (_stmt.isNull(_columnIndexOfRemoteId)) {
            _tmpRemoteId = null
          } else {
            _tmpRemoteId = _stmt.getText(_columnIndexOfRemoteId)
          }
          val _tmpSyncedAt: Long?
          if (_stmt.isNull(_columnIndexOfSyncedAt)) {
            _tmpSyncedAt = null
          } else {
            _tmpSyncedAt = _stmt.getLong(_columnIndexOfSyncedAt)
          }
          val _tmpPendingSync: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPendingSync).toInt()
          _tmpPendingSync = _tmp != 0
          _item =
              BusinessEntity(_tmpId,_tmpName,_tmpDescription,_tmpCurrencySymbol,_tmpCreatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getById(id: String): Flow<BusinessEntity?> {
    val _sql: String = "SELECT * FROM businesses WHERE id = ? LIMIT 1"
    return createFlow(__db, false, arrayOf("businesses")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCurrencySymbol: Int = getColumnIndexOrThrow(_stmt, "currencySymbol")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: BusinessEntity?
        if (_stmt.step()) {
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpDescription: String?
          if (_stmt.isNull(_columnIndexOfDescription)) {
            _tmpDescription = null
          } else {
            _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          }
          val _tmpCurrencySymbol: String
          _tmpCurrencySymbol = _stmt.getText(_columnIndexOfCurrencySymbol)
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          val _tmpRemoteId: String?
          if (_stmt.isNull(_columnIndexOfRemoteId)) {
            _tmpRemoteId = null
          } else {
            _tmpRemoteId = _stmt.getText(_columnIndexOfRemoteId)
          }
          val _tmpSyncedAt: Long?
          if (_stmt.isNull(_columnIndexOfSyncedAt)) {
            _tmpSyncedAt = null
          } else {
            _tmpSyncedAt = _stmt.getLong(_columnIndexOfSyncedAt)
          }
          val _tmpPendingSync: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfPendingSync).toInt()
          _tmpPendingSync = _tmp != 0
          _result =
              BusinessEntity(_tmpId,_tmpName,_tmpDescription,_tmpCurrencySymbol,_tmpCreatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
