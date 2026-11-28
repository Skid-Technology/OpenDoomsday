package com.doomsdayclient.jvm;

import com.doomsdayclient.DoomsDay;
import com.doomsdayclient.bridge.NativeBridge;
import com.doomsdayclient.logging.ClientLog;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.collections.FastArrayList;
import com.doomsdayclient.util.memory.UnsafeMemory;

public final class ClientDiagnosticsRunner {
  private static long address;
  private static volatile boolean enabled;
  public static boolean active;
  private static volatile boolean visible;
  public static int index;
  private static volatile boolean initialized;
  public static long handle;
  private static volatile boolean running;
  private static volatile boolean loaded;
  public static long timestamp;
  private static volatile boolean ready;
  private static FastArrayList fastArrayList = new FastArrayList();
  private static FastArrayList fastArrayList2 = new FastArrayList();
  private static FastArrayList fastArrayList3 = new FastArrayList();
  public NativeBridge nativeBridge;
  public static ClientDiagnosticsRunner clientDiagnosticsRunner;
  private static int count;
  private boolean cancelled;

  public ClientDiagnosticsRunner(NativeBridge nativeBridge2) {
    this.nativeBridge = nativeBridge2;
  }

  public final void setProtectedString(ProtectedString protectedString) {
    if (address == 0L && protectedString != null) {
      long longValue;
      address =
          protectedString != null && (longValue = UnsafeMemory.getLong(protectedString)) != 0L
              ? longValue
              : DoomsDay.getLong();
    }
  }

  public final void execute() {
    ProbeUtil probeUtil = new ProbeUtil();
    this.applyProbeUtil(probeUtil, 12000, null, 5, 20);
  }

  public final void tick() {
    synchronized (this) {
      for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
        ((TelemetryDataCollector) fastArrayList2.getObject(index2)).execute();
        ((TelemetryDataCollector) fastArrayList2.getObject(index2)).tick();
      }
    }
  }

  public final void update() {
    synchronized (this) {
      for (int index2 = 0; index2 < fastArrayList.getIndex(); index2++) {
        ((TelemetryDataCollector) fastArrayList.getObject(index2)).execute();
        ((TelemetryDataCollector) fastArrayList.getObject(index2)).tick();
      }

      synchronized (this) {
        for (int index3 = 0; index3 < fastArrayList3.getIndex(); index3++) {
          ((TelemetryDataCollector) fastArrayList3.getObject(index3)).execute();
          ((TelemetryDataCollector) fastArrayList3.getObject(index3)).tick();
        }
      }
    }
  }

  public final void onUpdate() {
    if (!enabled) {
      new ClientDiagnosticsThread(this).start();
    }
  }

  public final void setBoolean(boolean booleanValue) {
    if (address == 0L && booleanValue) {
      address = DoomsDay.getLong();
    }

    long address2 = address;
    if (!enabled && address2 != 0L) {
      ProbeUtil probeUtil = new ProbeUtil(address2 / 43200000L);
      ProbeUtil probeUtil2 = new ProbeUtil(address2 / 86400000L);
      ProbeUtil probeUtil3 = new ProbeUtil(address2 / 129600000L);
      ProbeUtil probeUtil4 = new ProbeUtil(address2 / 172800000L);
      this.applyProbeUtil(probeUtil, 15000);
      this.applyProbeUtil(probeUtil2, 15000);
      this.applyProbeUtil(probeUtil3, 5000);
      this.applyProbeUtil(probeUtil4, 3500);
      this.applyInt(32, address2 / 86400000L);
      ClientLog.setProtectedCharSeque(StringTable.STR_TIME_GENERATED);
      enabled = true;
    }
  }

  public final void applyInt(int longValue, int intValue) {
    if (!loaded && intValue > 0) {
      ProbeUtil probeUtil = new ProbeUtil(longValue);
      this.applyProbeUtil(probeUtil, intValue);
      this.applyInt(64, (long) longValue);
      this.applyProbeUtil(new ProbeUtil(longValue + 31), 7500, fastArrayList, 4, 7);
      ClientLog.setProtectedCharSeque(StringTable.STR_BYE_SERVER);
      loaded = true;
    }
  }

  public final void refresh() {
    if (timestamp != 0L && !ready) {
      ProbeUtil probeUtil = new ProbeUtil(timestamp);
      this.applyProbeUtil(probeUtil, 5000);
      ready = true;
      ClientLog.setProtectedCharSeque(StringTable.STR_CONFIGDATA_GENERATED);
    }
  }

  public final void clearState() {
    if (handle != 0L && !running) {
      ProbeUtil probeUtil = new ProbeUtil(handle);
      this.applyProbeUtil(probeUtil, 25000);
      this.applyInt(32, handle);
      running = true;
      ClientLog.setProtectedCharSeque(StringTable.STR_WMB_GENERATED);
    }
  }

  public final void reset2() {
    if (index != 0 && !initialized) {
      ProbeUtil probeUtil = new ProbeUtil(index);
      this.applyProbeUtil(probeUtil, 5000);
      initialized = true;
      ClientLog.setProtectedCharSeque(StringTable.STR_HWID_GENERATED);
    }
  }

  public final void reset3() {
    if (active && !visible) {
      ProbeUtil probeUtil = new ProbeUtil(74565L);
      this.applyProbeUtil(probeUtil, 15000);
      visible = true;
      ClientLog.setProtectedCharSeque(StringTable.STR_VM_GENERATED);
    }
  }

  private static byte getByte(byte byteValue) {
    return byteValue >= 65 && byteValue <= 90 ? (byte) (byteValue + 32) : byteValue;
  }

  private void applyProbeUtil(
      ProbeUtil probeUtil, int count2, FastArrayList fastArrayList4, int intValue, int intValue2) {
    synchronized (this) {
      for (int index2 = 0; index2 < count2; index2++) {
        int count3;
        byte[] byteValues =
            new byte
                [(count3 = intValue + probeUtil.findInt(intValue2 - intValue)) + 1 + count3 % 4];
        if (index2 % 2 == 0) {
          byteValues[0] = (byte) (32 + probeUtil.findInt(90));

          for (int byteValueIndex = 1; byteValueIndex < count3; byteValueIndex++) {
            byte byteValue;
            if (getByte(byteValue = (byte) (32 + probeUtil.findInt(90)))
                != getByte(byteValues[byteValueIndex - 1])) {
              byteValues[byteValueIndex] = byteValue;
            }
          }
        } else {
          byteValues[0] = (byte) (65 + probeUtil.findInt(57));

          for (int byteValueIndex2 = 1; byteValueIndex2 < count3; byteValueIndex2++) {
            byte byteValue2;
            if (getByte(byteValue2 = (byte) (65 + probeUtil.findInt(57)))
                != getByte(byteValues[byteValueIndex2 - 1])) {
              byteValues[byteValueIndex2] = byteValue2;
            }
          }
        }

        count += byteValues.length;
        if (fastArrayList4 != null) {
          this.getTelemetryDataColle(fastArrayList4).setByteArray(byteValues);
          UnsafeMemory.setByteArray(byteValues);
        }
      }
    }
  }

  public final void setIntArray(int[] intArray) {
    synchronized (this) {
      for (int index2 = 0; index2 < fastArrayList2.getIndex(); index2++) {
        try {
          ((TelemetryDataCollector) fastArrayList2.getObject(index2)).setIntArray(intArray);
        } catch (Throwable exception) {
          ClientLog.applyThrowable(exception);
        }
      }

      for (int index3 = 0; index3 < fastArrayList.getIndex(); index3++) {
        try {
          ((TelemetryDataCollector) fastArrayList.getObject(index3)).setIntArray(intArray);
        } catch (Throwable exception2) {
          ClientLog.applyThrowable(exception2);
        }
      }

      for (int index4 = 0; index4 < fastArrayList3.getIndex(); index4++) {
        try {
          ((TelemetryDataCollector) fastArrayList3.getObject(index4)).setIntArray(intArray);
        } catch (Throwable exception3) {
          ClientLog.applyThrowable(exception3);
        }
      }
    }
  }

  private TelemetryDataCollector getTelemetryDataColle(FastArrayList fastArrayList4) {
    TelemetryDataCollector telemetryDataColle;
    if (fastArrayList4.getIndex() == 0) {
      telemetryDataColle = new TelemetryDataCollector(this.nativeBridge);
      fastArrayList4.matchesObject(telemetryDataColle);
    } else if ((telemetryDataColle =
            (TelemetryDataCollector) fastArrayList4.getObject(fastArrayList4.getIndex() - 1))
        .isActive()) {
      telemetryDataColle = new TelemetryDataCollector(this.nativeBridge);
      fastArrayList4.matchesObject(telemetryDataColle);
    }

    return telemetryDataColle;
  }

  private void applyProbeUtil(ProbeUtil probeUtil, int intValue) {
    this.applyProbeUtil(probeUtil, intValue, fastArrayList, 5, 20);
  }

  public final void reset4() {
    synchronized (this) {
      if (this.cancelled) {
        return;
      }

      this.cancelled = true;
    }

    this.applyProbeUtil(new ProbeUtil(860385841L), 80000, fastArrayList2, 5, 20);
    this.applyProbeUtil(new ProbeUtil(860386864L), 7500, fastArrayList, 4, 7);
  }

  private void applyInt(int intValue, long longValue) {
    try {
      this.applyInt(intValue, longValue, fastArrayList3);
      this.applyLong(longValue ^ 2114990467584564L, fastArrayList3);
    } catch (Throwable exception) {
      ClientLog.applyThrowable(exception);
    }
  }

  private void applyLong(long longValue, FastArrayList fastArrayList4) {
    synchronized (this) {
      ProtectedString text = StringTable.STR_112345XXZZA;
      ProtectedString abcrty00000000000 = StringTable.STR_ABCRTY00000000000;
      ProtectedString text2 = StringTable.STR_01234;
      ProtectedString text3 = StringTable.STR_012342;
      ProtectedString text4 = StringTable.STR_0_A;
      ProtectedString text5 = StringTable.STR_222_22_00;
      ProtectedString ttttt = StringTable.STR_TTTTT;
      ProtectedString lLLL = StringTable.STR_L_L_L_L;
      ProtectedString[] texts =
          new ProtectedString[] {text, abcrty00000000000, text2, text3, text4, text5, ttttt, lLLL};
      ProbeUtil probeUtil = new ProbeUtil(longValue);
      ProtectedStringBuilder builder = new ProtectedStringBuilder();

      for (int index2 = 0; index2 < 999; index2++) {
        int count2 = 5 + probeUtil.findInt(15);
        text3 = texts[probeUtil.findInt(texts.length)];

        for (int index3 = 0; index3 < count2; index3++) {
          builder.appendChar(text3.getChar(probeUtil.findInt(text3.getInt())));
        }

        int total;
        if ((total = probeUtil.findInt(42)) > 38) {
          total += probeUtil.findInt(20);
        }

        byte[] byteValues = new byte[builder.getInt() + total];

        for (int byteValueIndex = 0; byteValueIndex < builder.getInt(); byteValueIndex++) {
          byteValues[byteValueIndex] = (byte) builder.getChar(byteValueIndex);
        }

        builder.update();
        this.getTelemetryDataColle(fastArrayList4).setByteArray(byteValues);
        UnsafeMemory.setByteArray(byteValues);
      }
    }
  }

  private void applyInt(int count2, long longValue, FastArrayList fastArrayList4) {
    synchronized (this) {
      ProtectedString[] texts =
          new ProtectedString[] {
            StringTable.STR_COM_GOOGLE_GSON_GSONBUILDER,
            StringTable.STR_COM_GOOGLE_GSON_FIELDNAMINGSTRATEG,
            StringTable.STR_COM_GOOGLE_GSON_TONUMBERSTRATEGY,
            StringTable.STR_COM_GOOGLE_GSON_TYPEADAPTERFACTORY,
            StringTable.STR_COM_GOOGLE_GSON_TYPEADAPTER,
            StringTable.STR_COM_GOOGLE_GSON_LONGSERIALIZATIONP,
            StringTable.protectedString49,
            StringTable.STR_COM_GOOGLE_GSON_JSONNULL,
            StringTable.STR_COM_GOOGLE_GSON_JSONPRIMITIVE,
            StringTable.STR_COM_GOOGLE_GSON_FIELDNAMINGPOLICY,
            StringTable.STR_COM_GOOGLE_GSON_TONUMBERPOLICY,
            StringTable.STR_COM_GOOGLE_GSON_STREAM_MALFORMEDJS,
            StringTable.STR_COM_GOOGLE_GSON_JSONPARSEEXCEPTION,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_FORWARDI3,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_MULTIMAP,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_FORWARDI4,
            StringTable.STR_COM_GOOGLE_GSON_JSONSERIALIZER,
            StringTable.STR_COM_GOOGLE_GSON_JSONDESERIALIZER,
            StringTable.STR_COM_GOOGLE_GSON_JSONOBJECT,
            StringTable.STR_COM_GOOGLE_GSON_JSONARRAY,
            StringTable.STR_COM_GOOGLE_GSON_INSTANCECREATOR,
            StringTable.STR_COM_GOOGLE_GSON_REFLECT_TYPETOKEN,
            StringTable.STR_COM_GOOGLE_GSON_STREAM_JSONWRITER,
            StringTable.STR_COM_GOOGLE_GSON_JSONIOEXCEPTION,
            StringTable.STR_COM_GOOGLE_GSON_STREAM_JSONREADER,
            StringTable.STR_COM_GOOGLE_GSON_JSONSERIALIZATIONC,
            StringTable.STR_COM_GOOGLE_GSON_JSONDESERIALIZATIO,
            StringTable.STR_COM_GOOGLE_GSON_JSONSYNTAXEXCEPTIO,
            StringTable.STR_COM_GOOGLE_GSON_GSON,
            StringTable.STR_COM_GOOGLE_GSON_STREAM_JSONTOKEN,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_LINKEDHA,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ABSTRACT6,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_SETMULTI,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ABSTRACT4,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ABSTRACT5,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_MULTISET,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_PRECONDITIO,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_COLLECTP,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL5,
            StringTable.protectedString47,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_LISTS,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL8,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL4,
            StringTable.STR_IO_NETTY_UTIL_RESOURCELEAKDETECTOR,
            StringTable.STR_IO_NETTY_UTIL_RESOURCELEAK,
            StringTable.STR_IO_NETTY_UTIL_RESOURCELEAKTRACKER,
            StringTable.STR_IO_NETTY_UTIL_ASCIISTRING,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE17,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST11,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE20,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE18,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_FUNCTION,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST10,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE29,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE30,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE36,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE26,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_MAPS,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_SORTEDMA,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_MAPDIFFE,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_FUNCTION,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_UNMODIFI,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_BIMAP,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_CONVERTER,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL10,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL6,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_COLLECTI,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_JOINER,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE32,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE11,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE10,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE24,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST13,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_STACK,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST12,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE31,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE33,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE28,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BIDIRECTIONA,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE12,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_HASH,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST7,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST6,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTCOLL,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTITER,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_HASHCOMMON,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_HASHBIMA,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_HASHING,
            StringTable.STR_COM_GOOGLE_COMMON_CACHE_CACHELOADE,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE4,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2O4,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_ABSTRA5,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2O2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2O,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_ABSTRA4,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGSE,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGCO,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGIT,
            StringTable.STR_COM_GOOGLE_COMMON_PRIMITIVES_INTS,
            StringTable.STR_COM_GOOGLE_COMMON_CACHE_CACHEBUILD,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_SUPPLIER,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_TICKER,
            StringTable.STR_COM_GOOGLE_COMMON_CACHE_LOADINGCAC,
            StringTable.STR_COM_GOOGLE_COMMON_CACHE_CACHE,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_SUPPLIERS,
            StringTable.STR_COM_GOOGLE_COMMON_CACHE_CACHESTATS,
            StringTable.STR_COM_GOOGLE_COMMON_UTIL_CONCURRENT3,
            StringTable.STR_COM_GOOGLE_COMMON_CACHE_LOCALCACHE,
            StringTable.STR_COM_GOOGLE_COMMON_UTIL_CONCURRENT,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_MOREOBJECTS,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_EQUIVALENCE,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_PREDICATE,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_FUNCTIONALE,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_PAIRWISEEQU,
            StringTable.STR_COM_GOOGLE_COMMON_CACHE_WEIGHER,
            StringTable.STR_COM_GOOGLE_COMMON_CACHE_REMOVALLIS,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_SETS,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL17,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL7,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_TABLE,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL19,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL20,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_REGULARI4,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL2,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL3,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL13,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL14,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL21,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_SORTEDIT,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL22,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_REGULARI6,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_REGULARI3,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL12,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ORDERING,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_REVERSEO,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_NULLSFIR,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_NULLSLAS,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_COMPARAT,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_COMPOUND,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_EXPLICIT,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_USINGTOS,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_LEXICOGR,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ALLEQUAL,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_NATURALO,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_BYFUNCTI,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_REVERSEN,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_REGULARI,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_REGULARI5,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_SINGLETO3,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_DESCENDI,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL18,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_SINGLETO2,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_UNMODIFI2,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ABSTRACT,
            StringTable.protectedString48,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ITERABLE,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ITERATOR,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ABSTRACT2,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_PEEKINGI,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_COLLECTC,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL11,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_REGULARI2,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_SINGLETO,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_HASHBASE,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_STANDARD,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ABSTRACT7,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_PREDICATES,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_COMMONPATTE,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_JDKPATTERN,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INT2OBJ3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INT2OBJ2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INT2OBJ5,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_ABSTRAC2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_ABSTRAC,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTSET,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ARRAYTAB,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_TRANSFOR,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_TABLES,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ROWSORTE,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_DOUB7,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_DOUB3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_DOUB4,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_DOUB,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_ABST2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_DOUB9,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_ABST,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_DOUB5,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_DOUB8,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_DOUB2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_SHORTS_SHORT4,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_SHORTS_SHORT3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_SHORTS_SHORT2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_SHORTS_SHORT,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE22,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTARRA,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_ABSTRAC5,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTLIST,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTSTAC,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_ABSTRAC4,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTITER2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTLIST2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTBIDI2,
            StringTable.STR_COM_GOOGLE_COMMON_MATH_INTMATH,
            StringTable.STR_COM_GOOGLE_COMMON_MATH_MATHPRECOND,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_OBJECTS,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_EXTRAOBJECT,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE13,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE25,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST14,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE8,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE7,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE9,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST5,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST4,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_FLOATS_FLOAT,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_FLOATS_FLOAT2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE6,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE5,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INT2OBJ6,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTSORT,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTBIDI,
            StringTable.protectedString61,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_ABSTRAC3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE37,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE27,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTAVLT,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_ABSTRAC7,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_ABSTRAC6,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_MAPMAKER,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INT2OBJ4,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_SPLITTER,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_CHARMATCHER,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_ABSTRACTITE,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTCOMP2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTCOMP,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST15,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2O3,
            StringTable.STR_COM_GOOGLE_COMMON_REFLECT_TYPETOKE,
            StringTable.STR_COM_GOOGLE_COMMON_REFLECT_TYPECAPT,
            StringTable.STR_COM_GOOGLE_COMMON_REFLECT_INVOKABL,
            StringTable.STR_COM_GOOGLE_COMMON_REFLECT_ELEMENT,
            StringTable.STR_COM_GOOGLE_COMMON_REFLECT_TYPEVISI,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INT2OBJ,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTARRA2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2F2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_ABSTRA3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2F4,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2F3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2F,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_ABSTRA2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_ABSTRA,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTRBTR,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_COLLECTS,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL15,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL9,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_LISTMULT,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_IMMUTABL16,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_MULTIMAP2,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_MULTIMAP3,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_SORTEDSE,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_ABSTRACT3,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_EMPTYIMM,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE35,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2L2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONG2L,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_DOUBLES_DOUB6,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_FLUENTIT,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_OPTIONAL,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_PRESENT,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_ABSENT,
            StringTable.STR_IO_NETTY_HANDLER_CODEC_DECODEREXCE,
            StringTable.STR_IO_NETTY_HANDLER_CODEC_CODECEXCEPT,
            StringTable.STR_IO_NETTY_HANDLER_CODEC_ENCODEREXCE,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_QUEUES,
            StringTable.STR_COM_GOOGLE_COMMON_IO_FILES,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_TREETRAV,
            StringTable.STR_COM_GOOGLE_COMMON_IO_BYTESOURCE,
            StringTable.STR_COM_GOOGLE_COMMON_IO_BYTESINK,
            StringTable.STR_COM_GOOGLE_COMMON_IO_LINEPROCESSOR,
            StringTable.STR_COM_GOOGLE_GSON_ANNOTATIONS_JSONAD,
            StringTable.STR_COM_GOOGLE_GSON_ANNOTATIONS_SERIAL,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_CHARSETS,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_FORWARDI2,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_FORWARDI,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_FUNCTIONS,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_HASHMULT,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE34,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTOPEN,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTSETS,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INTITER3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE19,
            StringTable.protectedString62,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE23,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BYTES_BYTESE,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BYTES_BYTECO,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BYTES_BYTEIT,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BYTES_BYTEOP,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BYTES_ABSTRA2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BYTES_ABSTRA,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BYTES_BYTEIT2,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_FASTTHREA2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGLI,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGAR,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_ABSTRA7,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGST,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_ABSTRA6,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGIT2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGLI2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGBI,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_LONGS_LONGAR2,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_STOPWATCH,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_PLATFORM,
            StringTable.STR_COM_GOOGLE_COMMON_BASE_PATTERNCOMP,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_STREAMS,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE15,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE14,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE16,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST9,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_ABST8,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_BOO6,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_BOO3,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_BOO4,
            StringTable.STR_COM_GOOGLE_GSON_JSONPARSER,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_BOO,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_ABS2,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_BOO8,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_ABS,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_BOO5,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_BOO7,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_BOOLEANS_BOO2,
            StringTable.STR_COM_GOOGLE_COMMON_COLLECT_SORTEDLI,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_OBJECTS_OBJE21,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_SWAPPER,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_ARRAYS,
            StringTable.STR_COM_GOOGLE_COMMON_PRIMITIVES_FLOAT,
            StringTable.STR_IT_UNIMI_DSI_FASTUTIL_INTS_INT2INT,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELHANDLER,
            StringTable.STR_COM_GOOGLE_COMMON_UTIL_CONCURRENT2,
            StringTable.STR_COM_GOOGLE_COMMON_HASH_HASHING,
            StringTable.STR_COM_GOOGLE_COMMON_HASH_HASHFUNCTIO,
            StringTable.STR_COM_GOOGLE_COMMON_HASH_MESSAGEDIGE,
            StringTable.STR_COM_GOOGLE_COMMON_HASH_ABSTRACTSTR,
            StringTable.STR_COM_GOOGLE_COMMON_HASH_HASHER,
            StringTable.STR_COM_GOOGLE_COMMON_HASH_PRIMITIVESI,
            StringTable.STR_COM_GOOGLE_COMMON_HASH_ABSTRACTBYT,
            StringTable.STR_COM_GOOGLE_COMMON_HASH_ABSTRACTHAS,
            StringTable.STR_COM_GOOGLE_COMMON_HASH_HASHCODE,
            StringTable.STR_IO_NETTY_CHANNEL_SIMPLECHANNELINBO,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELINBOUNDHAN2,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELINBOUNDHAN,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELHANDLERADA,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_GENERICFU,
            StringTable.STR_IO_NETTY_UTIL_ATTRIBUTEKEY,
            StringTable.STR_IO_NETTY_UTIL_ABSTRACTCONSTANT,
            StringTable.STR_IO_NETTY_UTIL_CONSTANT,
            StringTable.STR_IO_NETTY_UTIL_CONSTANTPOOL,
            StringTable.STR_IO_NETTY_CHANNEL_NIO_NIOEVENTLOOPG,
            StringTable.STR_IO_NETTY_CHANNEL_MULTITHREADEVENTL,
            StringTable.STR_IO_NETTY_CHANNEL_EVENTLOOPGROUP,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_EVENTEXEC3,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_MULTITHRE,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_ABSTRACTE2,
            StringTable.STR_IO_NETTY_CHANNEL_EPOLL_EPOLLEVENTL,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTEVENTLOOPG,
            StringTable.STR_IO_NETTY_CHANNEL_EPOLL_EPOLL,
            StringTable.STR_IO_NETTY_CHANNEL_EPOLL_NATIVE,
            StringTable.STR_IO_NETTY_CHANNEL_SOCKET_NIO_NIOSOC,
            StringTable.STR_IO_NETTY_CHANNEL_SOCKET_SOCKETCHAN,
            StringTable.STR_IO_NETTY_CHANNEL_SOCKET_DUPLEXCHAN,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNEL,
            StringTable.STR_IO_NETTY_UTIL_ATTRIBUTEMAP,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELOUTBOUNDIN,
            StringTable.STR_IO_NETTY_CHANNEL_NIO_ABSTRACTNIOBY,
            StringTable.STR_IO_NETTY_CHANNEL_NIO_ABSTRACTNIOCH,
            StringTable.STR_IO_NETTY_CHANNEL_ABSTRACTCHANNEL,
            StringTable.STR_IO_NETTY_UTIL_DEFAULTATTRIBUTEMAP,
            StringTable.STR_IO_NETTY_BOOTSTRAP_BOOTSTRAP,
            StringTable.STR_IO_NETTY_BOOTSTRAP_ABSTRACTBOOTSTR,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELFACTORY,
            StringTable.STR_IO_NETTY_BOOTSTRAP_CHANNELFACTORY,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELFUTURE,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_FUTURE,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_EVENTEXEC,
            StringTable.STR_IO_NETTY_RESOLVER_ADDRESSRESOLVERG,
            StringTable.STR_IO_NETTY_RESOLVER_DEFAULTADDRESSRE,
            StringTable.STR_IO_NETTY_BOOTSTRAP_ABSTRACTBOOTSTR2,
            StringTable.STR_IO_NETTY_BOOTSTRAP_BOOTSTRAPCONFIG,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_PROMISE,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_FUTURELIS,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_EVENTEXEC2,
            StringTable.STR_IO_NETTY_CHANNEL_EVENTLOOP,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_ORDEREDEV,
            StringTable.STR_IO_NETTY_UTIL_NETTYRUNTIME,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTSELECTSTRA2,
            StringTable.STR_IO_NETTY_CHANNEL_SELECTSTRATEGYFAC,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_REJECTEDE2,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_REJECTEDE,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_THREADPER,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_DEFAULTEV,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_DEFAULTPR,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_ABSTRACTF,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_BLOCKINGO,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_GLOBALEVE,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_ABSTRACTS,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_ABSTRACTE,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_PROGRESSI2,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_PROGRESSI,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_SCHEDULED,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_SCHEDULED2,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_PROMISETA,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_DEFAULTTH,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_FAILEDFUT,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_COMPLETEF,
            StringTable.STR_IO_NETTY_CHANNEL_NIO_NIOEVENTLOOP,
            StringTable.STR_IO_NETTY_CHANNEL_SINGLETHREADEVENT,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_SINGLETHR,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_THREADPRO,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELPROMISE,
            StringTable.STR_IO_NETTY_UTIL_INTSUPPLIER,
            StringTable.STR_IO_NETTY_CHANNEL_EVENTLOOPEXCEPTIO,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELEXCEPTION,
            StringTable.protectedString59,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTSELECTSTRA,
            StringTable.STR_IO_NETTY_CHANNEL_SELECTSTRATEGY,
            StringTable.STR_IO_NETTY_CHANNEL_NIO_SELECTEDSELEC,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELINITIALIZE,
            StringTable.STR_IO_NETTY_CHANNEL_REFLECTIVECHANNEL,
            StringTable.STR_IO_NETTY_UTIL_ATTRIBUTE,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELPIPELINE,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELINBOUNDINV,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELID,
            StringTable.STR_IO_NETTY_CHANNEL_SOCKET_SOCKETCHAN2,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELCONFIG,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELMETADATA,
            StringTable.STR_IO_NETTY_BUFFER_BYTEBUF,
            StringTable.STR_IO_NETTY_UTIL_REFERENCECOUNTED,
            StringTable.STR_IO_NETTY_CHANNEL_FILEREGION,
            StringTable.STR_IO_NETTY_CHANNEL_VOIDCHANNELPROMIS,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELFUTURELIST,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTCHANNELPRO,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTCHANNELID,
            StringTable.STR_IO_NETTY_UTIL_NETUTIL,
            StringTable.STR_IO_NETTY_CHANNEL_SOCKET_CHANNELOUT,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELOUTBOUNDBU,
            StringTable.STR_IO_NETTY_UTIL_CONCURRENT_FASTTHREA,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTCHANNELPIP,
            StringTable.STR_IO_NETTY_CHANNEL_ABSTRACTCHANNELHA,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELHANDLERCON,
            StringTable.STR_IO_NETTY_UTIL_RESOURCELEAKHINT,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELOUTBOUNDHA,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTCHANNELHAN,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELPIPELINEEX,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELPROGRESSIV2,
            StringTable.STR_IO_NETTY_CHANNEL_CHANNELPROGRESSIV,
            StringTable.STR_IO_NETTY_CHANNEL_SUCCEEDEDCHANNELF,
            StringTable.STR_IO_NETTY_CHANNEL_COMPLETECHANNELFU,
            StringTable.STR_IO_NETTY_CHANNEL_SOCKET_DEFAULTSOC,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTCHANNELCON,
            StringTable.STR_IO_NETTY_CHANNEL_RECVBYTEBUFALLOCA,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTMESSAGESIZ,
            StringTable.STR_IO_NETTY_CHANNEL_MESSAGESIZEESTIMA,
            StringTable.STR_IO_NETTY_BUFFER_BYTEBUFALLOCATOR,
            StringTable.STR_IO_NETTY_CHANNEL_WRITEBUFFERWATERM,
            StringTable.STR_IO_NETTY_CHANNEL_ADAPTIVERECVBYTEB,
            StringTable.STR_IO_NETTY_CHANNEL_DEFAULTMAXMESSAGE,
            StringTable.STR_IO_NETTY_CHANNEL_MAXMESSAGESRECVBY,
            StringTable.STR_IO_NETTY_BUFFER_BYTEBUFUTIL,
            StringTable.STR_IO_NETTY_UTIL_BYTEPROCESSOR,
            StringTable.STR_IO_NETTY_BUFFER_UNPOOLEDUNSAFEDIRE,
            StringTable.STR_IO_NETTY_BUFFER_ABSTRACTREFERENCEC,
            StringTable.STR_IO_NETTY_BUFFER_ABSTRACTBYTEBUF,
            StringTable.STR_IO_NETTY_BUFFER_UNPOOLEDDIRECTBYTE,
            StringTable.STR_IO_NETTY_UTIL_CHARSETUTIL,
            StringTable.STR_IO_NETTY_BUFFER_POOLEDBYTEBUFALLOC,
            StringTable.STR_IO_NETTY_BUFFER_BYTEBUFALLOCATORME2,
            StringTable.STR_IO_NETTY_BUFFER_ABSTRACTBYTEBUFALL,
            StringTable.STR_IO_NETTY_BUFFER_EMPTYBYTEBUF,
            StringTable.STR_IO_NETTY_BUFFER_SIMPLELEAKAWAREBYT,
            StringTable.STR_IO_NETTY_BUFFER_WRAPPEDBYTEBUF,
            StringTable.STR_IO_NETTY_BUFFER_ADVANCEDLEAKAWAREB,
            StringTable.STR_IO_NETTY_BUFFER_COMPOSITEBYTEBUF,
            StringTable.STR_IO_NETTY_BUFFER_SIMPLELEAKAWARECOM,
            StringTable.STR_IO_NETTY_BUFFER_WRAPPEDCOMPOSITEBY,
            StringTable.STR_IO_NETTY_BUFFER_ADVANCEDLEAKAWAREC,
            StringTable.STR_IO_NETTY_BUFFER_BYTEBUFALLOCATORME,
            StringTable.STR_IO_NETTY_BUFFER_POOLEDBYTEBUF,
            StringTable.STR_IO_NETTY_BUFFER_UNPOOLEDHEAPBYTEBU,
            StringTable.protectedString58,
            StringTable.STR_IO_NETTY_BUFFER_POOLARENA,
            StringTable.STR_IO_NETTY_BUFFER_POOLARENAMETRIC,
            StringTable.STR_IO_NETTY_BUFFER_POOLEDHEAPBYTEBUF,
            StringTable.STR_IO_NETTY_BUFFER_POOLEDUNSAFEHEAPBY,
            StringTable.STR_IO_NETTY_BUFFER_POOLSUBPAGE,
            StringTable.STR_IO_NETTY_BUFFER_POOLSUBPAGEMETRIC,
            StringTable.STR_JAVA_UTIL_EVENTLISTENER,
            StringTable.STR_JAVA_UTIL_CONCURRENT_LOCKS_CONDITI,
            StringTable.STR_JAVA_UTIL_CONCURRENT_LINKEDBLOCKIN,
            StringTable.STR_JAVA_IO_STRINGWRITER,
            StringTable.STR_JAVA_UTIL_RESOURCEBUNDLE,
            StringTable.STR_JAVA_UTIL_SPI_TIMEZONENAMEPROVIDER,
            StringTable.STR_SUN_REFLECT_CLASSDEFINER,
            StringTable.STR_SUN_REFLECT_BYTEVECTOR,
            StringTable.STR_JAVA_LANG_REFLECT_PROXY,
            StringTable.STR_JAVA_LANG_REFLECT_INVOCATIONHANDLE,
            StringTable.STR_JAVA_UTIL_UUID,
            StringTable.STR_JAVA_UTIL_CONCURRENT_EXECUTOR,
            StringTable.STR_JAVA_UTIL_ENUMMAP,
            StringTable.STR_JAVA_UTIL_SPLITERATOR,
            StringTable.STR_JAVA_UTIL_STREAM_STREAM,
            StringTable.STR_JAVA_IO_OBJECTINPUT,
            StringTable.STR_JAVA_LANG_STRING2
          };
      ProtectedString[] texts2 =
          new ProtectedString[] {
            StringTable.STR_I2,
            StringTable.STR_J2,
            StringTable.STR_D,
            StringTable.STR_B2,
            StringTable.STR_F2,
            StringTable.STR_Z2
          };
      ProbeUtil probeUtil = new ProbeUtil(longValue);
      ProtectedStringBuilder builder = new ProtectedStringBuilder();

      for (int index2 = 0; index2 < count2; index2++) {
        int count3 = 2 + probeUtil.findInt(3);
        builder.appendChar('0');
        builder.appendChar('(');

        for (int index3 = 0; index3 < count3; index3++) {
          if ((probeUtil.findInt(100) < 15)) {
            builder.appendProtectedCharSeque(texts2[probeUtil.findInt(texts2.length)]);
          } else {
            ProtectedString text = texts[probeUtil.findInt(texts.length)];
            builder.appendChar('L');
            builder.appendProtectedCharSeque(text);
            builder.appendChar(';');
          }
        }

        builder.appendChar(')');
        int intValue;
        if ((intValue = probeUtil.findInt(10)) < 6) {
          builder.appendChar('V');
        } else if (intValue == 6) {
          builder.appendChar('I');
        } else if (intValue == 7) {
          builder.appendChar('L');
        } else if (intValue == 8) {
          builder.appendChar('F');
        } else if (intValue == 9) {
          builder.appendChar('D');
        }

        int intValue2 = probeUtil.findInt(6);
        byte[] byteValues = new byte[builder.getInt() + intValue2 + 1];

        for (int byteValueIndex = 0; byteValueIndex < builder.getInt(); byteValueIndex++) {
          byteValues[byteValueIndex] = (byte) builder.getChar(byteValueIndex);
        }

        for (int byteValueIndex2 = builder.getInt();
            byteValueIndex2 < byteValues.length;
            byteValueIndex2++) {
          byteValues[byteValueIndex2] = (byte) probeUtil.findInt(128);
        }

        byteValues[0] = (byte) builder.getInt();
        byteValues[builder.getInt()] = 0;
        builder.update();
        this.getTelemetryDataColle(fastArrayList4).setByteArray(byteValues);
        UnsafeMemory.setByteArray(byteValues);
      }
    }
  }
}
