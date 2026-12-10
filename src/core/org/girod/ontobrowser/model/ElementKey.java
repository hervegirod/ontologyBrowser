/*
Copyright (c) 2021, 2023, 2026 Hervé Girod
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

import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The element key, with a name and namespace.
 *
 * @version 0.22
 */
public class ElementKey implements Comparable<ElementKey>, Cloneable, Serializable {
   private static Pattern IRI_PAT = Pattern.compile("([a-zA-Z-0-9\\/:]+#)([a-zA-Z-0-9\\/]+)");
   public static final String XML_NAMESPACE = "http://www.w3.org/2001/XMLSchema#";
   /**
    * The Thing key.
    */
   public static final ElementKey THING = ElementKey.create("http://www.w3.org/2002/07/owl#", "Thing");
   /**
    * The Class key.
    */
   public static final ElementKey CLASS = ElementKey.create("http://www.w3.org/2002/07/owl#", "Class");   
   /**
    * The DatatypeProperty key.
    */
   public static final ElementKey DATATYPE_PROPERTY = ElementKey.create("http://www.w3.org/2002/07/owl#", "DatatypeProperty");   
   /**
    * The ObjectProperty key.
    */
   public static final ElementKey OBJECT_PROPERTY = ElementKey.create("http://www.w3.org/2002/07/owl#", "ObjectProperty");   
   /**
    * The SymmetricProperty key.
    */
   public static final ElementKey SYMMETRIC_PROPERTY = ElementKey.create("http://www.w3.org/2002/07/owl#", "SymmetricProperty");     
   /**
    * The AnnotationProperty key.
    */
   public static final ElementKey ANNOTATION_PROPERTY = ElementKey.create("http://www.w3.org/2002/07/owl#", "AnnotationProperty");  
   /**
    * The Ontology key.
    */
   public static final ElementKey ONTOLOGY = ElementKey.create("http://www.w3.org/2002/07/owl#", "Ontology");       
   /**
    * The Datatype key.
    */
   public static final ElementKey DATATYPE = ElementKey.create("http://www.w3.org/2000/01/rdf-schema#", "Datatype");  
   private static final Set<ElementKey> CONSTRUCTION_KEYS = new HashSet<>();  
   static {
      CONSTRUCTION_KEYS.add(CLASS);
      CONSTRUCTION_KEYS.add(DATATYPE_PROPERTY);      
      CONSTRUCTION_KEYS.add(OBJECT_PROPERTY); 
      CONSTRUCTION_KEYS.add(SYMMETRIC_PROPERTY); 
      CONSTRUCTION_KEYS.add(ANNOTATION_PROPERTY); 
      CONSTRUCTION_KEYS.add(DATATYPE); 
      CONSTRUCTION_KEYS.add(ONTOLOGY); 
   }
   private final String namespace;
   private final String name;

   public ElementKey(String name) {
      this.namespace = null;
      this.name = name;
   }

   public ElementKey(OwlSchema schema, String prefix, String name) {
      if (schema.hasNamespaceFromPrefix(prefix)) {
         this.namespace = schema.getNamespaceFromPrefix(prefix);
         this.name = name;
      } else {
         this.namespace = null;
         this.name = name;
      }
   }

   public ElementKey(String namespace, String name) {
      this.namespace = namespace;
      this.name = name;
   }

   /**
    * Return true if this key represents the Thing class.
    *
    * @return true if this key represents the Thing class
    */
   public boolean isThing() {
      return this.equals(ElementKey.THING);
   }
   
   /**
    * Return true if this is the Class definition Class.
    *
    * @return true if this is the Class definition Class
    */
   public boolean isClass() {
      return this.equals(ElementKey.CLASS);
   }
   
   /**
    * Return true if this is the DatatypeProperty definition Class.
    *
    * @return true if this is the DatatypeProperty definition Class
    */
   public boolean isDatatypeProperty() {
      return this.equals(ElementKey.DATATYPE_PROPERTY);
   }   
   
   /**
    * Return true if this is the ObjectProperty or SymmetricProperty definition Class.
    *
    * @return true if this is the ObjectProperty or SymmetricProperty definition Class
    */
   public boolean isObjectProperty() {
      return this.equals(ElementKey.OBJECT_PROPERTY) || this.equals(ElementKey.SYMMETRIC_PROPERTY);
   }      
   
   /**
    * Return true if this is the AnnotationProperty definition Class.
    *
    * @return true if this is the AnnotationProperty definition Class
    */
   public boolean isAnnotationProperty() {
      return this.equals(ElementKey.ANNOTATION_PROPERTY);
   }    
   
   /**
    * Return true if this is the Datatype definition Class.
    *
    * @return true if this is the Datatype definition Class
    */
   public boolean isDatatype() {
      return this.equals(ElementKey.DATATYPE);
   }       
   
   /**
    * Return true if this is the Ontology definition Class.
    *
    * @return true if this is the Ontology definition Class
    */
   public boolean isOntology() {
      return this.equals(ElementKey.ONTOLOGY);
   }         
   
   /**
    * Return true if this is a construction definition Class.
    *
    * @return true if this is a construction definition Class
    */
   public boolean isConstructionDefinitionClass() {
      return CONSTRUCTION_KEYS.contains(this);
   }         

   /**
    * Return the prefixed name for the key.
    *
    * @param schema the schema
    * @return the prefixed name
    */
   public String getPrefixedName(OwlSchema schema) {
      if (namespace == null) {
         return name;
      } else {
         String prefix = schema.getPrefix(namespace);
         if (prefix == null) {
            return name;
         } else {
            return prefix + ":" + name;
         }
      }
   }

   private boolean isIRI(String s) {
      Matcher m = IRI_PAT.matcher(s);
      return m.matches();
   }

   public URI toURI() {
      String uriAsString;
      if (isIRI(name)) {
         uriAsString = name;
      } else {
         uriAsString = namespace + name;
      }
      try {
         return new URI(uriAsString);
      } catch (URISyntaxException ex) {
         return null;
      }
   }

   public static ElementKey createFromURI(String uriAsString) {
      if (uriAsString.contains("#")) {
         int index = uriAsString.indexOf("#");
         String namespace = uriAsString.substring(0, index + 1);
         String name = uriAsString.substring(index + 1);
         return create(namespace, name);
      } else {
         return null;
      }
   }

   public static ElementKey create(String name) {
      ElementKey key = new ElementKey(name);
      return key;
   }

   public static ElementKey create(String namespace, String name) {
      ElementKey key = new ElementKey(namespace, name);
      return key;
   }

   @Override
   public ElementKey clone() {
      try {
         Object o = super.clone();
         return (ElementKey) o;
      } catch (CloneNotSupportedException ex) {
         return null;
      }
   }

   @Override
   public int hashCode() {
      int hash = 3;
      hash = 79 * hash + Objects.hashCode(this.namespace);
      hash = 79 * hash + Objects.hashCode(this.name);
      return hash;
   }

   @Override
   public String toString() {
      if (namespace == null) {
         return name;
      } else if (namespace.endsWith("#")) {
         return namespace + name;         
      } else {
         return namespace + ":" + name;
      }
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
      final ElementKey other = (ElementKey) obj;
      if (!Objects.equals(this.namespace, other.namespace)) {
         return false;
      }
      if (!Objects.equals(this.name, other.name)) {
         return false;
      }
      return true;
   }

   @Override
   public int compareTo(ElementKey o) {
      if (o.namespace == null && namespace == null) {
         return name.compareTo(o.name);
      } else if (o.namespace == null) {
         return 1;
      } else if (namespace == null) {
         return -1;
      } else {
         int compared = namespace.compareTo(o.namespace);
         if (compared == 0) {
            return name.compareTo(o.name);
         } else {
            return compared;
         }
      }
   }

   public String getName() {
      return name;
   }

   public String getNamespace() {
      return namespace;
   }
}
