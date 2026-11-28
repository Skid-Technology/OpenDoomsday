package com.doomsdayclient.mapping;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class MappedMethodRef {
  public String string;
  public String string2;
  public String string3;
  public String string4;
  public String string5;
  public String string6;

  public MappedMethodRef(
      String string7,
      String string22,
      String string32,
      String string42,
      String string52,
      String string62) {
    this.string = string7;
    this.string2 = string22;
    this.string3 = string32;
    this.string4 = string42;
    this.string5 = string52;
    this.string6 = string62;
  }

  public MappedMethodRef(DataInputStream input) throws IOException {
    this.string = input.readUTF();
    this.string2 = input.readUTF();
    this.string3 = input.readUTF();
    this.string4 = input.readUTF();
    this.string5 = input.readUTF();
    this.string6 = input.readUTF();
  }

  public void setDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
    dataOutputStream.writeUTF(this.string);
    dataOutputStream.writeUTF(this.string2);
    dataOutputStream.writeUTF(this.string3);
    dataOutputStream.writeUTF(this.string4);
    dataOutputStream.writeUTF(this.string5);
    dataOutputStream.writeUTF(this.string6);
  }
}
