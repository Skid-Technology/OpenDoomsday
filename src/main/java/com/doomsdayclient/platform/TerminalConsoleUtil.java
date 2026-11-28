package com.doomsdayclient.platform;

import com.doomsdayclient.exception.ClientRuntimeException;
import com.doomsdayclient.lib.asm.ClassWriter;
import com.doomsdayclient.lib.asm.Label;
import com.doomsdayclient.lib.asm.MethodVisitor;
import com.doomsdayclient.lib.asm.Opcodes;
import com.doomsdayclient.platform.probe.ProbeUtil;
import com.doomsdayclient.platform.security.SecurityManagerGuard;
import com.doomsdayclient.text.StringTable;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.ServerSocket;
import java.net.Socket;

public class TerminalConsoleUtil {
  private static byte[] getByteArray(String[] strings) {
    ClassWriter classWriter = new ClassWriter();
    char[] characters = new char[6];
    ProbeUtil probeUtil = new ProbeUtil();

    for (int characterIndex = 0; characterIndex < characters.length; characterIndex++) {
      characters[characterIndex] = (char) (probeUtil.findInt(26) + 97);
    }

    strings[0] = new String(characters);
    classWriter.applyInt(52, 33, strings[0], null, "java/lang/Thread", null);
    classWriter.createFieldVisitor(0, "err", "Z", null, null);
    classWriter.createFieldVisitor(0, "is", "Ljava/io/InputStream;", null, null);
    MethodVisitor methodVisitor;
    (methodVisitor =
            classWriter.createMethodVisitor(1, "<init>", "(Ljava/io/InputStream;Z)V", null, null))
        .updateInt(25, 0);
    methodVisitor.applyInt(183, "java/lang/Thread", "<init>", "()V", false);
    methodVisitor.updateInt(25, 0);
    methodVisitor.updateInt(25, 1);
    methodVisitor.applyInt(181, strings[0], "is", "Ljava/io/InputStream;");
    methodVisitor.updateInt(25, 0);
    methodVisitor.updateInt(21, 2);
    methodVisitor.applyInt(181, strings[0], "err", "Z");
    methodVisitor.setInt(177);
    methodVisitor.processInt(2, 3);
    methodVisitor.execute();
    MethodVisitor methodVisitor2 =
        classWriter.createMethodVisitor(9, "main", "([Ljava/lang/String;)V", null, null);
    Label label = new Label();
    Label label2 = new Label();
    Label label3 = new Label();
    methodVisitor2.applyLabel(label, label2, label3, "java/lang/Throwable");
    Label label4 = new Label();
    Label label5 = new Label();
    Label label6 = new Label();
    methodVisitor2.applyLabel(label4, label5, label6, "java/lang/Throwable");
    methodVisitor2.setLabel(label);
    methodVisitor2.applyInt(187, "java/net/Socket");
    methodVisitor2.setInt(89);
    methodVisitor2.setObject("localhost");
    methodVisitor2.updateInt(25, 0);
    methodVisitor2.setInt(3);
    methodVisitor2.setInt(50);
    methodVisitor2.applyInt(184, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I", false);
    methodVisitor2.applyInt(183, "java/net/Socket", "<init>", "(Ljava/lang/String;I)V", false);
    methodVisitor2.updateInt(58, 1);
    methodVisitor2.applyInt(187, "java/net/Socket");
    methodVisitor2.setInt(89);
    methodVisitor2.setObject("localhost");
    methodVisitor2.updateInt(25, 0);
    methodVisitor2.setInt(3);
    methodVisitor2.setInt(50);
    methodVisitor2.applyInt(184, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I", false);
    methodVisitor2.applyInt(183, "java/net/Socket", "<init>", "(Ljava/lang/String;I)V", false);
    methodVisitor2.updateInt(58, 2);
    methodVisitor2.applyInt(187, strings[0]);
    methodVisitor2.setInt(89);
    methodVisitor2.updateInt(25, 1);
    methodVisitor2.applyInt(
        182, "java/net/Socket", "getInputStream", "()Ljava/io/InputStream;", false);
    methodVisitor2.setInt(3);
    methodVisitor2.applyInt(183, strings[0], "<init>", "(Ljava/io/InputStream;Z)V", false);
    methodVisitor2.updateInt(58, 3);
    methodVisitor2.applyInt(187, strings[0]);
    methodVisitor2.setInt(89);
    methodVisitor2.updateInt(25, 2);
    methodVisitor2.applyInt(
        182, "java/net/Socket", "getInputStream", "()Ljava/io/InputStream;", false);
    methodVisitor2.setInt(3);
    methodVisitor2.applyInt(183, strings[0], "<init>", "(Ljava/io/InputStream;Z)V", false);
    methodVisitor2.updateInt(58, 4);
    methodVisitor2.updateInt(25, 3);
    methodVisitor2.applyInt(182, strings[0], "start", "()V", false);
    methodVisitor2.updateInt(25, 4);
    methodVisitor2.applyInt(182, strings[0], "start", "()V", false);
    methodVisitor2.updateInt(25, 3);
    methodVisitor2.applyInt(182, strings[0], "join", "()V", false);
    methodVisitor2.updateInt(25, 4);
    methodVisitor2.applyInt(182, strings[0], "join", "()V", false);
    methodVisitor2.updateInt(25, 1);
    methodVisitor2.applyInt(182, "java/net/Socket", "close", "()V", false);
    methodVisitor2.updateInt(25, 2);
    methodVisitor2.applyInt(182, "java/net/Socket", "close", "()V", false);
    methodVisitor2.setLabel(label2);
    methodVisitor2.applyInt(167, label4);
    methodVisitor2.setLabel(label3);
    methodVisitor2.applyInt(4, 0, null, 1, new Object[] {"java/lang/Throwable"});
    methodVisitor2.updateInt(58, 1);
    methodVisitor2.setLabel(label4);
    methodVisitor2.applyInt(3, 0, null, 0, null);
    methodVisitor2.applyInt(178, "java/lang/System", "out", "Ljava/io/PrintStream;");
    methodVisitor2.setObject(StringTable.STR_NPRESS_ENTER_TO_EXIT.readString());
    methodVisitor2.applyInt(182, "java/io/PrintStream", "print", "(Ljava/lang/String;)V", false);
    methodVisitor2.applyInt(178, "java/lang/System", "out", "Ljava/io/PrintStream;");
    methodVisitor2.applyInt(182, "java/io/PrintStream", "flush", "()V", false);
    methodVisitor2.applyInt(178, "java/lang/System", "in", "Ljava/io/InputStream;");
    methodVisitor2.applyInt(182, "java/io/InputStream", "read", "()I", false);
    methodVisitor2.setInt(87);
    methodVisitor2.setInt(3);
    methodVisitor2.applyInt(184, "java/lang/System", "exit", "(I)V", false);
    methodVisitor2.setLabel(label5);
    label = new Label();
    methodVisitor2.applyInt(167, label);
    methodVisitor2.setLabel(label6);
    methodVisitor2.applyInt(4, 0, null, 1, new Object[] {"java/lang/Throwable"});
    methodVisitor2.updateInt(58, 1);
    methodVisitor2.setLabel(label);
    methodVisitor2.applyInt(3, 0, null, 0, null);
    methodVisitor2.setInt(177);
    methodVisitor2.processInt(5, 5);
    methodVisitor2.execute();
    MethodVisitor methodVisitor3 = classWriter.createMethodVisitor(1, "run", "()V", null, null);
    label = new Label();
    Label label7 = new Label();
    label3 = new Label();
    methodVisitor3.applyLabel(label, label7, label3, "java/lang/Throwable");
    methodVisitor3.setLabel(label);
    methodVisitor3.applyInt(17, 8192);
    methodVisitor3.applyInt(188, 8);
    methodVisitor3.updateInt(58, 2);
    methodVisitor3.updateInt(25, 0);
    methodVisitor3.applyInt(180, strings[0], "err", "Z");
    label4 = new Label();
    methodVisitor3.applyInt(153, label4);
    label5 = new Label();
    methodVisitor3.applyInt(167, label5);
    label6 = new Label();
    methodVisitor3.setLabel(label6);
    methodVisitor3.applyInt(1, 2, new Object[] {Opcodes.INTEGER2, "[B"}, 0, null);
    methodVisitor3.applyInt(178, "java/lang/System", "err", "Ljava/io/PrintStream;");
    methodVisitor3.updateInt(25, 2);
    methodVisitor3.setInt(3);
    methodVisitor3.updateInt(21, 1);
    methodVisitor3.applyInt(182, "java/io/PrintStream", "write", "([BII)V", false);
    methodVisitor3.setLabel(label5);
    methodVisitor3.applyInt(
        0, 3, new Object[] {strings[0], Opcodes.INTEGER, "[B"}, 0, new Object[0]);
    methodVisitor3.updateInt(25, 0);
    methodVisitor3.applyInt(180, strings[0], "is", "Ljava/io/InputStream;");
    methodVisitor3.updateInt(25, 2);
    methodVisitor3.applyInt(182, "java/io/InputStream", "read", "([B)I", false);
    methodVisitor3.setInt(89);
    methodVisitor3.updateInt(54, 1);
    methodVisitor3.setInt(2);
    methodVisitor3.applyInt(163, label6);
    label = new Label();
    methodVisitor3.applyInt(167, label);
    label5 = new Label();
    methodVisitor3.setLabel(label5);
    methodVisitor3.applyInt(
        0, 3, new Object[] {strings[0], Opcodes.INTEGER2, "[B"}, 0, new Object[0]);
    methodVisitor3.applyInt(178, "java/lang/System", "out", "Ljava/io/PrintStream;");
    methodVisitor3.updateInt(25, 2);
    methodVisitor3.setInt(3);
    methodVisitor3.updateInt(21, 1);
    methodVisitor3.applyInt(182, "java/io/PrintStream", "write", "([BII)V", false);
    methodVisitor3.setLabel(label4);
    methodVisitor3.applyInt(
        0, 3, new Object[] {strings[0], Opcodes.INTEGER, "[B"}, 0, new Object[0]);
    methodVisitor3.updateInt(25, 0);
    methodVisitor3.applyInt(180, strings[0], "is", "Ljava/io/InputStream;");
    methodVisitor3.updateInt(25, 2);
    methodVisitor3.applyInt(182, "java/io/InputStream", "read", "([B)I", false);
    methodVisitor3.setInt(89);
    methodVisitor3.updateInt(54, 1);
    methodVisitor3.setInt(2);
    methodVisitor3.applyInt(163, label5);
    methodVisitor3.setLabel(label7);
    methodVisitor3.applyInt(167, label);
    methodVisitor3.setLabel(label3);
    methodVisitor3.applyInt(
        0, 1, new Object[] {strings[0]}, 1, new Object[] {"java/lang/Throwable"});
    methodVisitor3.updateInt(58, 1);
    methodVisitor3.setLabel(label);
    methodVisitor3.applyInt(3, 0, null, 0, null);
    methodVisitor3.setInt(177);
    methodVisitor3.processInt(4, 3);
    methodVisitor3.execute();
    return classWriter.getByteArray();
  }

  public static SecurityManagerGuard transfer() {
    try {
      String property = System.getProperty("java.io.tmpdir");
      String[] texts;
      String[] strings = texts = new String[1];
      byte[] bytes = getByteArray(strings);
      File file = new File(property, texts[0] + ".class");
      RandomAccessFile randomAccessFile;
      (randomAccessFile = new RandomAccessFile(file, "rw")).write(bytes);
      file.setExecutable(true);
      ServerSocket serverSocket = new ServerSocket(0);
      if (WindowsEnvironmentKeys.isSupported()) {
        new ProcessBuilder(
                StringTable.STR_CMD.readString(),
                StringTable.STR_C3.readString(),
                StringTable.STR_START3.readString(),
                StringTable.STR_CMD.readString(),
                StringTable.STR_K.readString(),
                StringTable.STR_JAVA.readString(),
                StringTable.STR_CP.readString(),
                file.getParent() + File.separatorChar,
                texts[0],
                "" + serverSocket.getLocalPort())
            .start();
      } else if (WindowsEnvironmentKeys.isActive2()) {
        try {
          new ProcessBuilder(
                  StringTable.STR_GNOME_TERMINAL.readString(),
                  StringTable.STR_SYMBOL_5A0.readString(),
                  StringTable.STR_JAVA.readString(),
                  StringTable.STR_CP.readString(),
                  file.getParent() + File.separatorChar,
                  texts[0],
                  "" + serverSocket.getLocalPort())
              .start();
        } catch (Exception exception) {
          try {
            String text =
                StringTable.STR_COMMAND.readString()
                    + StringTable.STR_JAVA.readString()
                    + " "
                    + StringTable.STR_CP.readString()
                    + " "
                    + file.getParent()
                    + File.separatorChar
                    + " "
                    + texts[0]
                    + " "
                    + serverSocket.getLocalPort()
                    + '"';
            new ProcessBuilder(StringTable.STR_LXTERMINAL.readString(), text).start();
          } catch (Exception exception2) {
            try {
              String text2 =
                  "\""
                      + StringTable.STR_JAVA.readString()
                      + " "
                      + StringTable.STR_CP.readString()
                      + " "
                      + file.getParent()
                      + File.separatorChar
                      + " "
                      + texts[0]
                      + " "
                      + serverSocket.getLocalPort()
                      + '"';
              new ProcessBuilder(StringTable.STR_KONSOLE.readString(), "-e", text2).start();
            } catch (Exception exception3) {
            }

            try {
              String text3 =
                  "\""
                      + StringTable.STR_JAVA.readString()
                      + " "
                      + StringTable.STR_CP.readString()
                      + " "
                      + file.getParent()
                      + File.separatorChar
                      + " "
                      + texts[0]
                      + " "
                      + serverSocket.getLocalPort()
                      + '"';
              new ProcessBuilder(StringTable.STR_XTERM.readString(), "-e", text3).start();
            } catch (Exception exception4) {
            }
          }
        }
      } else if (WindowsEnvironmentKeys.canRun()) {
        new ProcessBuilder(
                StringTable.STR_OSASCRIPT.readString(),
                "-e",
                StringTable.STR_TELL_APPLICATION_TERMINAL_TO_DO_SC.readString()
                    + file.getParent()
                    + File.separatorChar
                    + " "
                    + texts[0]
                    + " "
                    + serverSocket.getLocalPort()
                    + "\\\"")
            .start();
      }

      Socket socket = serverSocket.accept();
      Socket socket2 = serverSocket.accept();
      randomAccessFile.seek(0L);
      randomAccessFile.write(new byte[bytes.length]);
      randomAccessFile.seek(0L);
      randomAccessFile.close();
      file.delete();
      serverSocket.close();
      return new SecurityManagerGuard(socket.getOutputStream(), socket2.getOutputStream());
    } catch (Exception exception5) {
      throw new ClientRuntimeException(exception5);
    }
  }
}
