/*
Copyright (c) 2026 Hervé Girod
All rights reserved.

Redistribution and use in source and binary forms, with or without
modification, are permitted provided that the following conditions are met:

1. Redistributions of source code must retain the above copyright notice, this
   list of conditions and the following disclaimer.

2. Redistributions in binary form must reproduce the above copyright notice,
   this list of conditions and the following disclaimer in the documentation
   and/or other materials provided with the distribution.

3. Neither the name of the copyright holder nor the names of its
   contributors may be used to endorse or promote products derived from
   this software without specific prior written permission.

THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.

Alternatively if you have any questions about this project, you can visit
the project website at the project page on https://github.com/hervegirod/ontologyBrowser
 */
package org.girod.ontobrowser.gui;

import java.util.SortedMap;
import java.util.TreeMap;

/**
 * The packages connexion styles.
 *
 * @since 0.19
 */
public class PackageConnexionStyles {
   private ConnexionStyle defaultStyle = new ConnexionStyle();
   private SortedMap<Integer, ConnexionStyle> styles = new TreeMap<>();

   public PackageConnexionStyles() {
   }

   public void reset() {
      defaultStyle = new ConnexionStyle();
      styles.clear();
   }

   public void setDefaultStyle(float width, String color) {
      defaultStyle.width = width;
      defaultStyle.color = color;
   }

   public ConnexionStyle getStyle(int countConnexions) {
      if (styles.isEmpty()) {
         return defaultStyle;
      }
      if (styles.firstKey() > countConnexions) {
         return defaultStyle;
      } else if (styles.lastKey() < countConnexions) {
         ConnexionStyle style = styles.get(styles.lastKey());
         return style;
      } else {
         SortedMap<Integer, ConnexionStyle> headMap = styles.tailMap(countConnexions);
         ConnexionStyle style = headMap.get(headMap.firstKey());
         return style;
      }
   }

   public void addConnexionStyle(int from, float width, String color) {
      ConnexionStyle style = new ConnexionStyle(from, width, color);
      styles.put(from, style);
   }

   public class ConnexionStyle implements Comparable<ConnexionStyle> {
      private final int from;
      private float width;
      private String color;

      private ConnexionStyle() {
         this.from = -1;
         this.width = 1f;
         this.color = "black";
      }

      private ConnexionStyle(int from, float width, String color) {
         this.from = from;
         this.width = width;
         this.color = color;
      }

      public float getWidth() {
         return width;
      }

      public int from() {
         return from;
      }

      public String getColor() {
         return color;
      }

      @Override
      public int hashCode() {
         int hash = 7;
         hash = 37 * hash + this.from;
         return hash;
      }

      @Override
      public boolean equals(Object obj) {
         if (this == obj) {
            return true;
         }
         if (obj == null) {
            return false;
         }
         if (getClass() != obj.getClass()) {
            return false;
         }
         final ConnexionStyle other = (ConnexionStyle) obj;
         if (this.from != other.from) {
            return false;
         }
         return true;
      }

      @Override
      public int compareTo(ConnexionStyle o) {
         if (from < o.from) {
            return -1;
         } else if (from > o.from) {
            return 1;
         } else {
            return 0;
         }
      }
   }
}
