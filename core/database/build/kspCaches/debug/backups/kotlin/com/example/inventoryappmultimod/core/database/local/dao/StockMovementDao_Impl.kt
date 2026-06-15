package com.example.inventoryappmultimod.core.database.local.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.inventoryappmultimod.core.database.local.dto.MonthlyProfitEntity
import com.example.inventoryappmultimod.core.database.local.dto.TopProductDto
import com.example.inventoryappmultimod.core.database.local.entity.StockMovementEntity
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Double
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
public class StockMovementDao_Impl(
  __db: RoomDatabase,
) : StockMovementDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfStockMovementEntity: EntityInsertAdapter<StockMovementEntity>

  private val __deleteAdapterOfStockMovementEntity: EntityDeleteOrUpdateAdapter<StockMovementEntity>

  private val __updateAdapterOfStockMovementEntity: EntityDeleteOrUpdateAdapter<StockMovementEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfStockMovementEntity = object : EntityInsertAdapter<StockMovementEntity>()
        {
      protected override fun createQuery(): String =
          "INSERT OR REPLACE INTO `stock_movements` (`id`,`businessId`,`productId`,`type`,`quantity`,`unitCostAtMoment`,`unitSalePriceAtMoment`,`totalProfit`,`date`,`note`,`createdAt`,`remoteId`,`syncedAt`,`pendingSync`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: StockMovementEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.businessId)
        statement.bindText(3, entity.productId)
        statement.bindText(4, entity.type)
        statement.bindDouble(5, entity.quantity)
        statement.bindDouble(6, entity.unitCostAtMoment)
        statement.bindDouble(7, entity.unitSalePriceAtMoment)
        statement.bindDouble(8, entity.totalProfit)
        statement.bindLong(9, entity.date)
        val _tmpNote: String? = entity.note
        if (_tmpNote == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpNote)
        }
        statement.bindLong(11, entity.createdAt)
        val _tmpRemoteId: String? = entity.remoteId
        if (_tmpRemoteId == null) {
          statement.bindNull(12)
        } else {
          statement.bindText(12, _tmpRemoteId)
        }
        val _tmpSyncedAt: Long? = entity.syncedAt
        if (_tmpSyncedAt == null) {
          statement.bindNull(13)
        } else {
          statement.bindLong(13, _tmpSyncedAt)
        }
        val _tmp: Int = if (entity.pendingSync) 1 else 0
        statement.bindLong(14, _tmp.toLong())
      }
    }
    this.__deleteAdapterOfStockMovementEntity = object :
        EntityDeleteOrUpdateAdapter<StockMovementEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `stock_movements` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: StockMovementEntity) {
        statement.bindText(1, entity.id)
      }
    }
    this.__updateAdapterOfStockMovementEntity = object :
        EntityDeleteOrUpdateAdapter<StockMovementEntity>() {
      protected override fun createQuery(): String =
          "UPDATE OR ABORT `stock_movements` SET `id` = ?,`businessId` = ?,`productId` = ?,`type` = ?,`quantity` = ?,`unitCostAtMoment` = ?,`unitSalePriceAtMoment` = ?,`totalProfit` = ?,`date` = ?,`note` = ?,`createdAt` = ?,`remoteId` = ?,`syncedAt` = ?,`pendingSync` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: StockMovementEntity) {
        statement.bindText(1, entity.id)
        statement.bindText(2, entity.businessId)
        statement.bindText(3, entity.productId)
        statement.bindText(4, entity.type)
        statement.bindDouble(5, entity.quantity)
        statement.bindDouble(6, entity.unitCostAtMoment)
        statement.bindDouble(7, entity.unitSalePriceAtMoment)
        statement.bindDouble(8, entity.totalProfit)
        statement.bindLong(9, entity.date)
        val _tmpNote: String? = entity.note
        if (_tmpNote == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpNote)
        }
        statement.bindLong(11, entity.createdAt)
        val _tmpRemoteId: String? = entity.remoteId
        if (_tmpRemoteId == null) {
          statement.bindNull(12)
        } else {
          statement.bindText(12, _tmpRemoteId)
        }
        val _tmpSyncedAt: Long? = entity.syncedAt
        if (_tmpSyncedAt == null) {
          statement.bindNull(13)
        } else {
          statement.bindLong(13, _tmpSyncedAt)
        }
        val _tmp: Int = if (entity.pendingSync) 1 else 0
        statement.bindLong(14, _tmp.toLong())
        statement.bindText(15, entity.id)
      }
    }
  }

  public override suspend fun insert(movement: StockMovementEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __insertAdapterOfStockMovementEntity.insert(_connection, movement)
  }

  public override suspend fun delete(movement: StockMovementEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __deleteAdapterOfStockMovementEntity.handle(_connection, movement)
  }

  public override suspend fun update(movement: StockMovementEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __updateAdapterOfStockMovementEntity.handle(_connection, movement)
  }

  public override fun getByBusinessId(businessId: String): Flow<List<StockMovementEntity>> {
    val _sql: String = "SELECT * FROM stock_movements WHERE businessId = ? ORDER BY date DESC"
    return createFlow(__db, false, arrayOf("stock_movements")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfProductId: Int = getColumnIndexOrThrow(_stmt, "productId")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfQuantity: Int = getColumnIndexOrThrow(_stmt, "quantity")
        val _columnIndexOfUnitCostAtMoment: Int = getColumnIndexOrThrow(_stmt, "unitCostAtMoment")
        val _columnIndexOfUnitSalePriceAtMoment: Int = getColumnIndexOrThrow(_stmt,
            "unitSalePriceAtMoment")
        val _columnIndexOfTotalProfit: Int = getColumnIndexOrThrow(_stmt, "totalProfit")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<StockMovementEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: StockMovementEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpProductId: String
          _tmpProductId = _stmt.getText(_columnIndexOfProductId)
          val _tmpType: String
          _tmpType = _stmt.getText(_columnIndexOfType)
          val _tmpQuantity: Double
          _tmpQuantity = _stmt.getDouble(_columnIndexOfQuantity)
          val _tmpUnitCostAtMoment: Double
          _tmpUnitCostAtMoment = _stmt.getDouble(_columnIndexOfUnitCostAtMoment)
          val _tmpUnitSalePriceAtMoment: Double
          _tmpUnitSalePriceAtMoment = _stmt.getDouble(_columnIndexOfUnitSalePriceAtMoment)
          val _tmpTotalProfit: Double
          _tmpTotalProfit = _stmt.getDouble(_columnIndexOfTotalProfit)
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpNote: String?
          if (_stmt.isNull(_columnIndexOfNote)) {
            _tmpNote = null
          } else {
            _tmpNote = _stmt.getText(_columnIndexOfNote)
          }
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
              StockMovementEntity(_tmpId,_tmpBusinessId,_tmpProductId,_tmpType,_tmpQuantity,_tmpUnitCostAtMoment,_tmpUnitSalePriceAtMoment,_tmpTotalProfit,_tmpDate,_tmpNote,_tmpCreatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getByProductId(productId: String): Flow<List<StockMovementEntity>> {
    val _sql: String = "SELECT * FROM stock_movements WHERE productId = ? ORDER BY date DESC"
    return createFlow(__db, false, arrayOf("stock_movements")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, productId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfProductId: Int = getColumnIndexOrThrow(_stmt, "productId")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfQuantity: Int = getColumnIndexOrThrow(_stmt, "quantity")
        val _columnIndexOfUnitCostAtMoment: Int = getColumnIndexOrThrow(_stmt, "unitCostAtMoment")
        val _columnIndexOfUnitSalePriceAtMoment: Int = getColumnIndexOrThrow(_stmt,
            "unitSalePriceAtMoment")
        val _columnIndexOfTotalProfit: Int = getColumnIndexOrThrow(_stmt, "totalProfit")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<StockMovementEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: StockMovementEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpProductId: String
          _tmpProductId = _stmt.getText(_columnIndexOfProductId)
          val _tmpType: String
          _tmpType = _stmt.getText(_columnIndexOfType)
          val _tmpQuantity: Double
          _tmpQuantity = _stmt.getDouble(_columnIndexOfQuantity)
          val _tmpUnitCostAtMoment: Double
          _tmpUnitCostAtMoment = _stmt.getDouble(_columnIndexOfUnitCostAtMoment)
          val _tmpUnitSalePriceAtMoment: Double
          _tmpUnitSalePriceAtMoment = _stmt.getDouble(_columnIndexOfUnitSalePriceAtMoment)
          val _tmpTotalProfit: Double
          _tmpTotalProfit = _stmt.getDouble(_columnIndexOfTotalProfit)
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpNote: String?
          if (_stmt.isNull(_columnIndexOfNote)) {
            _tmpNote = null
          } else {
            _tmpNote = _stmt.getText(_columnIndexOfNote)
          }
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
              StockMovementEntity(_tmpId,_tmpBusinessId,_tmpProductId,_tmpType,_tmpQuantity,_tmpUnitCostAtMoment,_tmpUnitSalePriceAtMoment,_tmpTotalProfit,_tmpDate,_tmpNote,_tmpCreatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getByDateRange(
    businessId: String,
    startDate: Long,
    endDate: Long,
  ): Flow<List<StockMovementEntity>> {
    val _sql: String = """
        |
        |        SELECT * FROM stock_movements 
        |        WHERE businessId = ? 
        |        AND date BETWEEN ? AND ?
        |        ORDER BY date DESC
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("stock_movements")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, startDate)
        _argIndex = 3
        _stmt.bindLong(_argIndex, endDate)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfProductId: Int = getColumnIndexOrThrow(_stmt, "productId")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfQuantity: Int = getColumnIndexOrThrow(_stmt, "quantity")
        val _columnIndexOfUnitCostAtMoment: Int = getColumnIndexOrThrow(_stmt, "unitCostAtMoment")
        val _columnIndexOfUnitSalePriceAtMoment: Int = getColumnIndexOrThrow(_stmt,
            "unitSalePriceAtMoment")
        val _columnIndexOfTotalProfit: Int = getColumnIndexOrThrow(_stmt, "totalProfit")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<StockMovementEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: StockMovementEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpProductId: String
          _tmpProductId = _stmt.getText(_columnIndexOfProductId)
          val _tmpType: String
          _tmpType = _stmt.getText(_columnIndexOfType)
          val _tmpQuantity: Double
          _tmpQuantity = _stmt.getDouble(_columnIndexOfQuantity)
          val _tmpUnitCostAtMoment: Double
          _tmpUnitCostAtMoment = _stmt.getDouble(_columnIndexOfUnitCostAtMoment)
          val _tmpUnitSalePriceAtMoment: Double
          _tmpUnitSalePriceAtMoment = _stmt.getDouble(_columnIndexOfUnitSalePriceAtMoment)
          val _tmpTotalProfit: Double
          _tmpTotalProfit = _stmt.getDouble(_columnIndexOfTotalProfit)
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpNote: String?
          if (_stmt.isNull(_columnIndexOfNote)) {
            _tmpNote = null
          } else {
            _tmpNote = _stmt.getText(_columnIndexOfNote)
          }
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
              StockMovementEntity(_tmpId,_tmpBusinessId,_tmpProductId,_tmpType,_tmpQuantity,_tmpUnitCostAtMoment,_tmpUnitSalePriceAtMoment,_tmpTotalProfit,_tmpDate,_tmpNote,_tmpCreatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getByProductAndDateRange(
    productId: String,
    startDate: Long,
    endDate: Long,
  ): Flow<List<StockMovementEntity>> {
    val _sql: String = """
        |
        |        SELECT * FROM stock_movements 
        |        WHERE productId = ? 
        |        AND date BETWEEN ? AND ?
        |        ORDER BY date DESC
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("stock_movements")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, productId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, startDate)
        _argIndex = 3
        _stmt.bindLong(_argIndex, endDate)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfProductId: Int = getColumnIndexOrThrow(_stmt, "productId")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfQuantity: Int = getColumnIndexOrThrow(_stmt, "quantity")
        val _columnIndexOfUnitCostAtMoment: Int = getColumnIndexOrThrow(_stmt, "unitCostAtMoment")
        val _columnIndexOfUnitSalePriceAtMoment: Int = getColumnIndexOrThrow(_stmt,
            "unitSalePriceAtMoment")
        val _columnIndexOfTotalProfit: Int = getColumnIndexOrThrow(_stmt, "totalProfit")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<StockMovementEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: StockMovementEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpProductId: String
          _tmpProductId = _stmt.getText(_columnIndexOfProductId)
          val _tmpType: String
          _tmpType = _stmt.getText(_columnIndexOfType)
          val _tmpQuantity: Double
          _tmpQuantity = _stmt.getDouble(_columnIndexOfQuantity)
          val _tmpUnitCostAtMoment: Double
          _tmpUnitCostAtMoment = _stmt.getDouble(_columnIndexOfUnitCostAtMoment)
          val _tmpUnitSalePriceAtMoment: Double
          _tmpUnitSalePriceAtMoment = _stmt.getDouble(_columnIndexOfUnitSalePriceAtMoment)
          val _tmpTotalProfit: Double
          _tmpTotalProfit = _stmt.getDouble(_columnIndexOfTotalProfit)
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpNote: String?
          if (_stmt.isNull(_columnIndexOfNote)) {
            _tmpNote = null
          } else {
            _tmpNote = _stmt.getText(_columnIndexOfNote)
          }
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
              StockMovementEntity(_tmpId,_tmpBusinessId,_tmpProductId,_tmpType,_tmpQuantity,_tmpUnitCostAtMoment,_tmpUnitSalePriceAtMoment,_tmpTotalProfit,_tmpDate,_tmpNote,_tmpCreatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getMonthlyProfits(
    businessId: String,
    startDate: Long,
    endDate: Long,
  ): List<MonthlyProfitEntity> {
    val _sql: String = """
        |
        |        SELECT 
        |            strftime('%Y', date / 1000, 'unixepoch') as year,
        |            strftime('%m', date / 1000, 'unixepoch') as month,
        |            SUM(totalProfit) as totalProfit,
        |            SUM(quantity * unitSalePriceAtMoment) as totalSales
        |        FROM stock_movements
        |        WHERE businessId = ? AND type = 'OUT'
        |        AND date >= ? AND date <= ?
        |        GROUP BY year, month
        |        ORDER BY year DESC, month DESC
        |        
        """.trimMargin()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, startDate)
        _argIndex = 3
        _stmt.bindLong(_argIndex, endDate)
        val _columnIndexOfYear: Int = 0
        val _columnIndexOfMonth: Int = 1
        val _columnIndexOfTotalProfit: Int = 2
        val _columnIndexOfTotalSales: Int = 3
        val _result: MutableList<MonthlyProfitEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: MonthlyProfitEntity
          val _tmpYear: String
          _tmpYear = _stmt.getText(_columnIndexOfYear)
          val _tmpMonth: String
          _tmpMonth = _stmt.getText(_columnIndexOfMonth)
          val _tmpTotalProfit: Double
          _tmpTotalProfit = _stmt.getDouble(_columnIndexOfTotalProfit)
          val _tmpTotalSales: Double
          _tmpTotalSales = _stmt.getDouble(_columnIndexOfTotalSales)
          _item = MonthlyProfitEntity(_tmpYear,_tmpMonth,_tmpTotalProfit,_tmpTotalSales)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getRecentMovements(businessId: String, limit: Int):
      Flow<List<StockMovementEntity>> {
    val _sql: String = """
        |
        |        SELECT * FROM stock_movements
        |        WHERE businessId = ?
        |        ORDER BY date DESC
        |        LIMIT ?
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("stock_movements")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, limit.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfBusinessId: Int = getColumnIndexOrThrow(_stmt, "businessId")
        val _columnIndexOfProductId: Int = getColumnIndexOrThrow(_stmt, "productId")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfQuantity: Int = getColumnIndexOrThrow(_stmt, "quantity")
        val _columnIndexOfUnitCostAtMoment: Int = getColumnIndexOrThrow(_stmt, "unitCostAtMoment")
        val _columnIndexOfUnitSalePriceAtMoment: Int = getColumnIndexOrThrow(_stmt,
            "unitSalePriceAtMoment")
        val _columnIndexOfTotalProfit: Int = getColumnIndexOrThrow(_stmt, "totalProfit")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfNote: Int = getColumnIndexOrThrow(_stmt, "note")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfRemoteId: Int = getColumnIndexOrThrow(_stmt, "remoteId")
        val _columnIndexOfSyncedAt: Int = getColumnIndexOrThrow(_stmt, "syncedAt")
        val _columnIndexOfPendingSync: Int = getColumnIndexOrThrow(_stmt, "pendingSync")
        val _result: MutableList<StockMovementEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: StockMovementEntity
          val _tmpId: String
          _tmpId = _stmt.getText(_columnIndexOfId)
          val _tmpBusinessId: String
          _tmpBusinessId = _stmt.getText(_columnIndexOfBusinessId)
          val _tmpProductId: String
          _tmpProductId = _stmt.getText(_columnIndexOfProductId)
          val _tmpType: String
          _tmpType = _stmt.getText(_columnIndexOfType)
          val _tmpQuantity: Double
          _tmpQuantity = _stmt.getDouble(_columnIndexOfQuantity)
          val _tmpUnitCostAtMoment: Double
          _tmpUnitCostAtMoment = _stmt.getDouble(_columnIndexOfUnitCostAtMoment)
          val _tmpUnitSalePriceAtMoment: Double
          _tmpUnitSalePriceAtMoment = _stmt.getDouble(_columnIndexOfUnitSalePriceAtMoment)
          val _tmpTotalProfit: Double
          _tmpTotalProfit = _stmt.getDouble(_columnIndexOfTotalProfit)
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpNote: String?
          if (_stmt.isNull(_columnIndexOfNote)) {
            _tmpNote = null
          } else {
            _tmpNote = _stmt.getText(_columnIndexOfNote)
          }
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
              StockMovementEntity(_tmpId,_tmpBusinessId,_tmpProductId,_tmpType,_tmpQuantity,_tmpUnitCostAtMoment,_tmpUnitSalePriceAtMoment,_tmpTotalProfit,_tmpDate,_tmpNote,_tmpCreatedAt,_tmpRemoteId,_tmpSyncedAt,_tmpPendingSync)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getTopSellingProduct(
    businessId: String,
    startDate: Long,
    endDate: Long,
  ): TopProductDto? {
    val _sql: String = """
        |
        |        SELECT p.name as productName, SUM(sm.quantity) as totalQuantity, NULL as totalProfit
        |        FROM stock_movements sm
        |        INNER JOIN products p ON sm.productId = p.id
        |        WHERE sm.businessId = ? AND sm.type = 'OUT'
        |        AND sm.date >= ? AND sm.date <= ?
        |        GROUP BY sm.productId
        |        ORDER BY totalQuantity DESC
        |        LIMIT 1
        |    
        """.trimMargin()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, startDate)
        _argIndex = 3
        _stmt.bindLong(_argIndex, endDate)
        val _columnIndexOfProductName: Int = 0
        val _columnIndexOfTotalQuantity: Int = 1
        val _columnIndexOfTotalProfit: Int = 2
        val _result: TopProductDto?
        if (_stmt.step()) {
          val _tmpProductName: String
          _tmpProductName = _stmt.getText(_columnIndexOfProductName)
          val _tmpTotalQuantity: Double?
          if (_stmt.isNull(_columnIndexOfTotalQuantity)) {
            _tmpTotalQuantity = null
          } else {
            _tmpTotalQuantity = _stmt.getDouble(_columnIndexOfTotalQuantity)
          }
          val _tmpTotalProfit: Double?
          if (_stmt.isNull(_columnIndexOfTotalProfit)) {
            _tmpTotalProfit = null
          } else {
            _tmpTotalProfit = _stmt.getDouble(_columnIndexOfTotalProfit)
          }
          _result = TopProductDto(_tmpProductName,_tmpTotalQuantity,_tmpTotalProfit)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getTopProfitableProduct(
    businessId: String,
    startDate: Long,
    endDate: Long,
  ): TopProductDto? {
    val _sql: String = """
        |
        |        SELECT p.name as productName, NULL as totalQuantity, SUM(sm.totalProfit) as totalProfit
        |        FROM stock_movements sm
        |        INNER JOIN products p ON sm.productId = p.id
        |        WHERE sm.businessId = ? AND sm.type = 'OUT'
        |        AND sm.date >= ? AND sm.date <= ?
        |        GROUP BY sm.productId
        |        ORDER BY totalProfit DESC
        |        LIMIT 1
        |    
        """.trimMargin()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, businessId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, startDate)
        _argIndex = 3
        _stmt.bindLong(_argIndex, endDate)
        val _columnIndexOfProductName: Int = 0
        val _columnIndexOfTotalQuantity: Int = 1
        val _columnIndexOfTotalProfit: Int = 2
        val _result: TopProductDto?
        if (_stmt.step()) {
          val _tmpProductName: String
          _tmpProductName = _stmt.getText(_columnIndexOfProductName)
          val _tmpTotalQuantity: Double?
          if (_stmt.isNull(_columnIndexOfTotalQuantity)) {
            _tmpTotalQuantity = null
          } else {
            _tmpTotalQuantity = _stmt.getDouble(_columnIndexOfTotalQuantity)
          }
          val _tmpTotalProfit: Double?
          if (_stmt.isNull(_columnIndexOfTotalProfit)) {
            _tmpTotalProfit = null
          } else {
            _tmpTotalProfit = _stmt.getDouble(_columnIndexOfTotalProfit)
          }
          _result = TopProductDto(_tmpProductName,_tmpTotalQuantity,_tmpTotalProfit)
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
