package com.doomsdayclient.logging;

import com.doomsdayclient.exception.ClientError;
import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.text.ProtectedCharSequence;
import com.doomsdayclient.text.ProtectedString;
import com.doomsdayclient.text.ProtectedStringBuilder;
import com.doomsdayclient.text.StringTable;
import com.doomsdayclient.util.memory.UnsafeMemory;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

public final class ClientLog {
  private static ProtectedStringBuilder protectedStringBuilder =
      new ProtectedStringBuilder(8192).configure();
  private static ProtectedStringBuilder protectedStringBuilder2 =
      new ProtectedStringBuilder(8192).configure();
  private static ProtectedStringBuilder protectedStringBuilder3 =
      new ProtectedStringBuilder(8192).configure();
  private static OutputStream outputStream = new ClientPrintStream();
  private static OutputStream outputStream2 = new ClientPrintStream();
  private static final byte[] BYTES = new byte[] {10};

  public static ProtectedStringBuilder getProtectedStringBuilder2() {
    return protectedStringBuilder2;
  }

  private static final void setProtectedStringBui(ProtectedStringBuilder protectedStringBui) {
    if (protectedStringBui.getInt() > 131072) {
      protectedStringBui.append(0, protectedStringBui.getInt() / 2);
    }
  }

  public static final void setObject(Object outputStream3) {
    if (outputStream3 instanceof OutputStream) {
      outputStream = (OutputStream) outputStream3;
      byte[] bytes = protectedStringBuilder.getByteArray();

      try {
        outputStream.write(bytes);
        return;
      } catch (IOException iOException) {
      }
    }
  }

  public static final void applyObject(Object outputStream22) {
    if (outputStream22 instanceof OutputStream) {
      outputStream2 = (OutputStream) outputStream22;
      byte[] bytes = protectedStringBuilder3.getByteArray();

      try {
        outputStream2.write(bytes);
        return;
      } catch (IOException iOException) {
      }
    }
  }

  public static synchronized void initialize() {
    byte[] bytes = BYTES;
    OutputStream outputStream3 = outputStream;

    try {
      outputStream3.write(bytes);
    } catch (IOException iOException) {
    }

    outputStream3 = outputStream;

    try {
      outputStream3.flush();
    } catch (IOException iOException2) {
    }
  }

  public static synchronized void onObject(Object value) {
    setProtectedStringBui(protectedStringBuilder);
    protectedStringBuilder.appendObject2(value);
    byte[] bytes = value.toString().getBytes(UnsafeMemory.charset);
    byte[] bytes2 = bytes;
    OutputStream outputStream3 = outputStream;

    try {
      outputStream3.write(bytes2);
    } catch (IOException iOException) {
    }

    bytes2 = BYTES;
    outputStream3 = outputStream;

    try {
      outputStream3.write(bytes2);
    } catch (IOException iOException2) {
    }

    outputStream3 = outputStream;

    try {
      outputStream3.flush();
    } catch (IOException iOException3) {
    }

    UnsafeMemory.setByteArray(bytes);
  }

  public static synchronized void setCharSequence(CharSequence charSequence) {
    setProtectedStringBui(protectedStringBuilder);
    protectedStringBuilder.appendObject2(charSequence);
    byte[] bytes = charSequence.toString().getBytes(UnsafeMemory.charset);
    byte[] bytes2 = bytes;
    OutputStream outputStream3 = outputStream;

    try {
      outputStream3.write(bytes2);
    } catch (IOException iOException) {
    }

    bytes2 = BYTES;
    outputStream3 = outputStream;

    try {
      outputStream3.write(bytes2);
    } catch (IOException iOException2) {
    }

    outputStream3 = outputStream;

    try {
      outputStream3.flush();
    } catch (IOException iOException3) {
    }

    UnsafeMemory.setByteArray(bytes);
  }

  public static synchronized void setProtectedCharSeque(ProtectedCharSequence protectedCharSeque) {
    setProtectedStringBui(protectedStringBuilder);
    protectedStringBuilder.withProtectedCharSeque(protectedCharSeque);
    byte[] bytes = protectedCharSeque.getByteArray();
    byte[] bytes2 = bytes;
    OutputStream outputStream3 = outputStream;

    try {
      outputStream3.write(bytes2);
    } catch (IOException iOException) {
    }

    bytes2 = BYTES;
    outputStream3 = outputStream;

    try {
      outputStream3.write(bytes2);
    } catch (IOException iOException2) {
    }

    outputStream3 = outputStream;

    try {
      outputStream3.flush();
    } catch (IOException iOException3) {
    }

    UnsafeMemory.setByteArray(bytes);
  }

  public static synchronized void applyProtectedStringBui(ProtectedStringBuilder builder) {
    setProtectedStringBui(protectedStringBuilder);
    protectedStringBuilder.withProtectedCharSeque(builder);
    byte[] bytes = builder.getByteArray();
    byte[] bytes2 = bytes;
    OutputStream outputStream3 = outputStream;

    try {
      outputStream3.write(bytes2);
    } catch (IOException iOException) {
    }

    outputStream3 = outputStream;

    try {
      outputStream3.flush();
    } catch (IOException iOException2) {
    }

    UnsafeMemory.setByteArray(bytes);
  }

  public static synchronized void setThrowable(Throwable throwable) {
    if (throwable instanceof ClientRuntimeException) {
      applyProtectedCharSeque(((ClientRuntimeException) throwable).readProtectedString());
    } else if (throwable.getMessage() != null) {
      applyProtectedCharSeque(new ProtectedString(throwable.getMessage()));
    } else {
      applyProtectedCharSeque(StringTable.STR_NULL3);
    }
  }

  public static synchronized void applyProtectedCharSeque(ProtectedCharSequence text) {
    setProtectedStringBui(protectedStringBuilder2);
    setProtectedStringBui(protectedStringBuilder);
    protectedStringBuilder2.withProtectedCharSeque(text);
    protectedStringBuilder.withProtectedCharSeque(text);
  }

  public static synchronized void setClassRef(Class classRef) {
    setProtectedStringBui(protectedStringBuilder);
    int intValue = protectedStringBuilder.getInt();
    protectedStringBuilder.appendProtectedCharSeque(StringTable.STR_CLASS3);
    protectedStringBuilder.appendClassRef(classRef);
    protectedStringBuilder.appendProtectedCharSeque(StringTable.STR_NOT_FOUND_EROR_DEMAP);
    int intValue2 = protectedStringBuilder.getInt();
    protectedStringBuilder.appendChar('\n');
    setProtectedCharSeque(protectedStringBuilder.createProtectedString(intValue, intValue2));
  }

  public static synchronized void onProtectedCharSeque(ProtectedCharSequence text) {
    setProtectedStringBui(protectedStringBuilder3);
    protectedStringBuilder3.withProtectedCharSeque(text);
    byte[] bytes = text.getByteArray();
    byte[] bytes2 = bytes;
    OutputStream outputStream22 = outputStream2;

    try {
      outputStream22.write(bytes2);
    } catch (IOException iOException) {
    }

    bytes2 = BYTES;
    outputStream22 = outputStream2;

    try {
      outputStream22.write(bytes2);
    } catch (IOException iOException2) {
    }

    outputStream22 = outputStream2;

    try {
      outputStream22.flush();
    } catch (IOException iOException3) {
    }

    UnsafeMemory.setByteArray(bytes);
  }

  private static synchronized void writeObject(Object value) {
    setProtectedStringBui(protectedStringBuilder3);
    protectedStringBuilder3.appendObject2(value);
    if (value != null) {
      byte[] bytes = value.toString().getBytes(UnsafeMemory.charset);
      byte[] bytes2 = bytes;
      OutputStream outputStream22 = outputStream2;

      try {
        outputStream22.write(bytes2);
      } catch (IOException iOException) {
      }

      UnsafeMemory.setByteArray(bytes);
    }

    byte[] bytes3 = BYTES;
    OutputStream outputStream23 = outputStream2;

    try {
      outputStream23.write(bytes3);
    } catch (IOException iOException2) {
    }

    outputStream23 = outputStream2;

    try {
      outputStream23.flush();
    } catch (IOException iOException3) {
    }
  }

  public static synchronized void resetState() {
    onThrowable(new Throwable());
  }

  public static synchronized void applyThrowable(Throwable exception) {
    onThrowable(exception);
  }

  private static void onThrowable(Throwable clientError) {
    ProtectedString suppressed3 = StringTable.STR_SUPPRESSED;
    ProtectedString causedBy = StringTable.STR_CAUSED_BY;
    Set entries;
    (entries = Collections.newSetFromMap(new IdentityHashMap())).add(clientError);
    if (clientError instanceof ClientError) {
      onProtectedCharSeque(((ClientError) clientError).readProtectedString());
    } else if (clientError instanceof ClientRuntimeException) {
      onProtectedCharSeque(((ClientRuntimeException) clientError).readProtectedString());
    } else {
      writeObject(clientError);
    }

    StackTraceElement[] stackTrace;
    StackTraceElement[] stackTraceElements;
    for (StackTraceElement stackTraceElement :
        stackTraceElements = stackTrace = clientError.getStackTrace()) {
      onProtectedCharSeque(
          new ProtectedStringBuilder(StringTable.STR_TAT2).withObject(stackTraceElement));
    }

    for (Throwable suppressed : clientError.getSuppressed()) {
      ProtectedString t3 = StringTable.STR_T3;
      Throwable suppressed2 = suppressed;
      applyThrowable(suppressed2, stackTrace, suppressed3, t3, entries);
    }

    Throwable cause;
    if ((cause = clientError.getCause()) != null) {
      ProtectedString empty4 = StringTable.STR_EMPTY4;
      applyThrowable(cause, stackTrace, causedBy, empty4, entries);
    }
  }

  private static void applyThrowable(
      Throwable clientError,
      StackTraceElement[] stackTraceElements,
      ProtectedString text,
      ProtectedCharSequence text2,
      Set entries) {
    do {
      ProtectedString suppressed3 = StringTable.STR_SUPPRESSED;
      ProtectedString causedBy = StringTable.STR_CAUSED_BY;
      if (entries.contains(clientError)) {
        onProtectedCharSeque(
            new ProtectedStringBuilder(StringTable.STR_T_CIRCULAR_REFERENCE2)
                .withObject(clientError)
                .appendChar(']'));
        return;
      }

      entries.add(clientError);
      StackTraceElement[] stackTrace;
      int stackTraceIndex = (stackTrace = clientError.getStackTrace()).length - 1;

      for (int stackTraceElementIndex = stackTraceElements.length - 1;
          stackTraceIndex >= 0
              && stackTraceElementIndex >= 0
              && stackTrace[stackTraceIndex].equals(stackTraceElements[stackTraceElementIndex]);
          stackTraceElementIndex += -1) {
        stackTraceIndex += -1;
      }

      int difference = stackTrace.length - 1 - stackTraceIndex;
      if (clientError instanceof ClientError) {
        ProtectedStringBuilder builder;
        (builder = new ProtectedStringBuilder(text2)).appendProtectedCharSeque(text);
        builder.appendProtectedCharSeque(((ClientError) clientError).readProtectedString());
        onProtectedCharSeque(builder);
      } else if (clientError instanceof ClientRuntimeException) {
        ProtectedStringBuilder builder2;
        (builder2 = new ProtectedStringBuilder(text2)).appendProtectedCharSeque(text);
        builder2.appendProtectedCharSeque(
            ((ClientRuntimeException) clientError).readProtectedString());
        onProtectedCharSeque(builder2);
      } else {
        onProtectedCharSeque(
            new ProtectedStringBuilder(text2)
                .appendProtectedCharSeque(text)
                .withObject(clientError));
      }

      for (int stackTraceIndex2 = 0; stackTraceIndex2 <= stackTraceIndex; stackTraceIndex2++) {
        onProtectedCharSeque(
            new ProtectedStringBuilder(text2)
                .appendProtectedCharSeque(StringTable.STR_TAT2)
                .withObject(stackTrace[stackTraceIndex2]));
      }

      if (difference != 0) {
        onProtectedCharSeque(
            new ProtectedStringBuilder(text2)
                .appendProtectedCharSeque(StringTable.STR_T4)
                .appendInt(difference)
                .appendProtectedCharSeque(StringTable.STR_MORE));
      }

      for (Throwable suppressed : clientError.getSuppressed()) {
        ProtectedStringBuilder builder3 = new ProtectedStringBuilder(text2).appendChar('\t');
        Throwable suppressed2 = suppressed;
        applyThrowable(suppressed2, stackTrace, suppressed3, builder3, entries);
      }

      Throwable cause = clientError.getCause();

      text = causedBy;
      stackTraceElements = stackTrace;
      clientError = cause;
    } while (clientError != null);
  }
}
