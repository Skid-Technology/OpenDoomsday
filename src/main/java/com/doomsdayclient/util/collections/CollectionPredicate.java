package com.doomsdayclient.util.collections;

public final class CollectionPredicate {
  public final Object object;
  public final Object object2;

  public CollectionPredicate(Object object3, Object object22) {
    this.object = object3;
    this.object2 = object22;
  }

  @Override
  public final int hashCode() {
    return (31 + (this.object == null ? 0 : this.object.hashCode())) * 31
        + (this.object2 == null ? 0 : this.object2.hashCode());
  }

  @Override
  public final boolean equals(Object other) {
    if (this == other) {
      return true;
    } else if (other == null) {
      return false;
    } else if (this.getClass() != other.getClass()) {
      return false;
    } else {
      CollectionPredicate collectionPredicate = (CollectionPredicate) other;
      if (this.object == null) {
        if (collectionPredicate.object != null) {
          return false;
        }
      } else if (!this.object.equals(collectionPredicate.object)) {
        return false;
      }

      if (this.object2 == null) {
        if (collectionPredicate.object2 != null) {
          return false;
        }
      } else if (!this.object2.equals(collectionPredicate.object2)) {
        return false;
      }

      return true;
    }
  }
}
