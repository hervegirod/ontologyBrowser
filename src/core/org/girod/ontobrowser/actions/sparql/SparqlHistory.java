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
package org.girod.ontobrowser.actions.sparql;

import java.util.ArrayList;
import java.util.List;

/**
 * The SPARQL history.
 *
 * @since 0.21
 */
public class SparqlHistory {
   private static SparqlHistory history = null;
   private final List<SparqlQuery> queries = new ArrayList<>();

   private SparqlHistory() {
   }

   public static SparqlHistory getInstance() {
      if (history == null) {
         history = new SparqlHistory();
      }
      return history;
   }

   public void clear() {
      queries.clear();
   }

   public SparqlQuery addQuery(String sparql, boolean isValid) {
      SparqlQuery query = new SparqlQuery(sparql, isValid);
      queries.add(query);
      return query;
   }

   public List<SparqlQuery> getQueries() {
      return queries;
   }

   public SparqlQuery getQuery(int index) {
      return queries.get(index);
   }

   public static class SparqlQuery {
      private final String sparql;
      private final boolean isValid;

      private SparqlQuery(String sparql, boolean isValid) {
         this.sparql = sparql;
         this.isValid = isValid;
      }

      public String getSparql() {
         return sparql;
      }

      @Override
      public String toString() {
         if (sparql.length() > 40) {
            return sparql.substring(0, 40);
         } else {
            return sparql;
         }
      }

      public boolean isValid() {
         return isValid;
      }

   }
}
