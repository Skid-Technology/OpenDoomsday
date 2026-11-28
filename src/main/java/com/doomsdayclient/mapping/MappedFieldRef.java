package com.doomsdayclient.mapping;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class MappedFieldRef {
  public String string;
  public String string2;
  public String string3;
  public String string4;
  public MethodMappingResolver methodMappingResolver;
  public MethodMappingResolver methodMappingResolver2;

  public MappedFieldRef(
      String string5,
      String string22,
      String string32,
      String string42,
      MethodMappingResolver methodMappingResolver3,
      MethodMappingResolver methodMappingResolver22) {
    this.string = string5;
    this.string2 = string22;
    this.string3 = string32;
    this.string4 = string42;
    this.methodMappingResolver = methodMappingResolver3;
    this.methodMappingResolver2 = methodMappingResolver22;
  }

  public MappedFieldRef(DataInputStream input) throws IOException {
    this.string = input.readUTF();
    this.string2 = input.readUTF();
    this.string3 = input.readUTF();
    this.string4 = input.readUTF();
    this.methodMappingResolver = new MethodMappingResolver(input.readUTF(), input.readUTF());
    this.methodMappingResolver2 = new MethodMappingResolver(input.readUTF(), input.readUTF());
  }

  public void setDataOutputStream(DataOutputStream dataOutputStream) throws IOException {
    dataOutputStream.writeUTF(this.string);
    dataOutputStream.writeUTF(this.string2);
    dataOutputStream.writeUTF(this.string3);
    dataOutputStream.writeUTF(this.string4);
    dataOutputStream.writeUTF(this.methodMappingResolver.string);
    dataOutputStream.writeUTF(this.methodMappingResolver.string2);
    dataOutputStream.writeUTF(this.methodMappingResolver2.string);
    dataOutputStream.writeUTF(this.methodMappingResolver2.string2);
  }
}
