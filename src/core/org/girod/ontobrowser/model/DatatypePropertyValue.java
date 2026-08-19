/*
Copyright (c) 2023, 2024, 2026 Hervé Girod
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
package org.girod.ontobrowser.model;

/**
 * Represents a datatype property value.
 *
 * @version 0.20
 */
public class DatatypePropertyValue extends PropertyValue<OwlDatatypeProperty> {
   private final OwlDatatype datatype;
   private final Object value;
   private final String lang;

   public DatatypePropertyValue(OwlDatatypeProperty property, OwlIndividual source, OwlDatatype datatype, Object value) {
      super(property, source);
      this.datatype = datatype;
      this.value = value;
      this.lang = null;
   }

   public DatatypePropertyValue(OwlDatatypeProperty property, OwlIndividual source, OwlDatatype datatype, Object value, String lang) {
      super(property, source);
      this.datatype = datatype;
      this.value = value;
      this.lang = lang;
   }

   /**
    * Return the datatype property. Identical as {@link #getProperty()}.
    *
    * @return the datatype property
    */
   public OwlDatatypeProperty getDatatypeProperty() {
      return property;
   }

   /**
    * Return the datatype.
    *
    * @return the datatype
    */
   public OwlDatatype getDatatype() {
      return datatype;
   }

   /**
    * Return the value as a String.
    *
    * @return the value
    */
   public Object getValue() {
      return value;
   }

   public String getLanguage() {
      return lang;
   }

   @Override
   public String toString() {
      if (lang != null) {
         return "\"" + value.toString() + "\"@" + lang;
      } else {
         return value.toString();
      } 
   }
}
