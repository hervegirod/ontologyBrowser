var maxCount = 30;
var index = null;
var theArray = null;
var theNames = null;
var theMeta = null;
var isSupportingAjax = true;
const TOC_CLASS = "toc";
const MOREINFO_CLASS = "moreInfo";
const NOTE_CLASS = "noteLink";
const TOOLTIP_CLASS = "tooltip";
const ARTICLE_CONTENT_CLASS = "articleContent";

function initSearch(searchResultContext) {
   String.prototype.removeDiacritics = function () {
      var diacritics = [
         [/[\300-\306]/g, 'A'],
         [/[\340-\346]/g, 'a'],
         [/[\310-\313]/g, 'E'],
         [/[\350-\353]/g, 'e'],
         [/[\314-\317]/g, 'I'],
         [/[\354-\357]/g, 'i'],
         [/[\322-\330]/g, 'O'],
         [/[\362-\370]/g, 'o'],
         [/[\331-\334]/g, 'U'],
         [/[\371-\374]/g, 'u'],
         [/[\321]/g, 'N'],
         [/[\361]/g, 'n'],
         [/[\307]/g, 'C'],
         [/[\347]/g, 'c']
      ];
      var s = this;
      for (var i = 0; i < diacritics.length; i++) {
         s = s.replace(diacritics[i][0], diacritics[i][1]);
      }
      return s;
   };
   var match = RegExp('[?&]search=([^&]*)').exec(window.location.search);
   var value = match && decodeURIComponent(match[1].replace(/\+/g, ' '));
   value = value.removeDiacritics();
   if (!index) {
      index = elasticlunr.Index.load(searchDump);
   }
   var result = index.search(value, {expand: true});

   if (result.length) {
      if (!theArray) {
         theArray = [];
         theMeta = [];
         theNames = [];
         var data = getFullTextContent();
         var i;
         for (i = 0; i < data.length; i++) {
            var id = data[i].id;
            var meta = data[i].meta;
            if (!theArray[id]) {
               theArray[id] = data[i].url;
               theNames[id] = data[i].name;
               theMeta[id] = data[i].meta;
            }
         }
      }

      var title = "<h1>Results for: ";
      title = title.concat(value, "</h1>");
      document.getElementById("title").innerHTML = title;

      var list = "<ul>";
      var count = result.length;
      if (count > maxCount) {
         count = maxCount;
      }
      var j;
      var indexedURLArray = [];
      for (j = 0; j < count; j++) {
         var ref = result[j].ref;
         list = list.concat("<li id=\"search_" + j + "\">");
         var theURL = theArray[ref];
         indexedURLArray[j] = theURL;
         var link = theURL + "?search=" + value;
         var meta = theMeta[ref];
         var desc = theNames[ref];
         list = list.concat("<a href=\"", link, "\">", desc, "</a>");
         list = list.concat(": ", meta);
         list = list.concat("</li>");
      }
      list = list.concat("</ul>");
      document.getElementById("results").innerHTML = list;

      // if searchResultContext is true, we will add the context for each result
      // we perform the creation oof the search in an async function nd we wait a little before calling the async function
      // to give time to the browser to show the results without the context before adding the context
      if (searchResultContext) {
         setTimeout(function () {
            addContext(count, indexedURLArray, value);
         }, 200);
      }
   }
}

async function addContext(count, indexedURLArray, value) {
   var i;
   for (i = 0; i < count; i++) {
      if (!isSupportingAjax) {
         break;
      }
      const list = document.getElementById("search_" + i);
      var theURL = indexedURLArray[i];
      addOneContext(i, theURL, value);
   }
}

function addOneContext(index, theURL, value) {
   if (!isSupportingAjax) {
      return;
   }
   const list = document.getElementById("search_" + index);
   try {
      getDocument(theURL, list, value);
   } catch (error) {
      isSupportingAjax = false;
   }
}

function getTextContent(node) {
   if (node.nodeType === Node.TEXT_NODE) {
      return node.nodeValue;
   } else if (node.nodeType !== Node.ELEMENT_NODE) {
      return null;
   }
   var nodeName = node.nodeName.toLowerCase();
   var text = null;
   var match = RegExp('h[0-9]+').exec(nodeName);
   if (match) {
      var walker = document.createTreeWalker(node, NodeFilter.SHOW_TEXT);
      while (walker.nextNode()) {
         var node2 = walker.currentNode;
         text = node2.nodeValue;
         break;
      }
      return text;
   }
   switch (nodeName) {
      case "b":
      case "i":
      case "u":
      case "code":
      {
         var walker = document.createTreeWalker(node, NodeFilter.SHOW_TEXT);
         while (walker.nextNode()) {
            var node2 = walker.currentNode;
            text = node2.nodeValue;
            break;
         }
         break;
      }
      case "a":
      case "span":
      {
         if (hasClassAttr(node, NOTE_CLASS)) {
            break;
         } else {
            text = node.innerText;
         }
         break;
      }
   }
   return text;
}

function isTerminalNode(node) {
   var nodeName = node.nodeName.toLowerCase();
   switch (nodeName) {
      case "br":
      case "hr":
      case "li":
         return true;
      case "span":
         return isTooltip(node);
      default:
         var match = RegExp('h[0-9]+').exec(nodeName);
         if (match) {
            return true;
         } else {
            return false;
         }
   }
}

function isTitle(node) {
   var nodeName = node.nodeName.toLowerCase();
   var match = RegExp('h[0-9]+').exec(nodeName);
   return match;
}

function isDocumentTitle(node) {
   var nodeName = node.nodeName.toLowerCase();
   return nodeName === "title";
}

function isInTOC(node) {
   var parent = node.parentNode;
   if (parent) {
      var parentName = parent.nodeName.toLowerCase();
      if (parentName === "div") {
         if (hasClassAttr(parent, TOC_CLASS)) {
            return true;
         }
      } else {
         var grandParent = parent.parentNode;
         if (grandParent) {
            var grandParentName = grandParent.nodeName.toLowerCase();
            if (grandParentName === "div") {
               if (hasClassAttr(grandParent, TOC_CLASS)) {
                  return true;
               }
            }
         }
      }
   }
   return false;
}

function isInMoreInfo(node) {
   var parentNode = node.parentNode;
   if (parentNode) {
      var parentName = parentNode.nodeName.toLowerCase();
      if (parentName === "div") {
         if (hasClassAttr(parentNode, MOREINFO_CLASS)) {
            return true;
         }
      }
      var grandParentNode = parentNode.parentNode;
      if (grandParentNode) {
         var grandParentName = grandParentNode.nodeName.toLowerCase();
         if (grandParentName === "div") {
            if (hasClassAttr(grandParentNode, MOREINFO_CLASS)) {
               return true;
            }
         }
      }
   }
   return false;
}

function hasClassAttr(node, className) {
   if (node.hasAttribute("class")) {
      var theClass = node.getAttribute("class");
      var words = theClass.split(/\s+/);
      return words.includes(className);
   } else {
      return false;
   }
}

function isArticleContent(node) {
   return hasClassAttr(node, ARTICLE_CONTENT_CLASS);
}

function isTextNode(node) {
   return node.nodeType === Node.TEXT_NODE;
}

function containsText(text, value) {
   if (!text) {
      return false;
   }
   var position = text.search(new RegExp(value, "i"));
   return position !== -1;
}

function isEmpty(text) {
   if (!text) {
      return true;
   } else {
      text = text.trim();
      return text.length === 0;
   }
}

function isTooltip(node) {
   var nodeName = node.nodeName.toLowerCase();
   return nodeName === "span" && hasClassAttr(node, TOOLTIP_CLASS);
}

function getContextualText(theURL, value) {
   var ajax = new XMLHttpRequest();
   ajax.open("GET", theURL, false);
   ajax.send();
   var html = document.createElement('html');
   var theText = ajax.responseText;
   html.innerHTML = theText;
   var walker = document.createTreeWalker(html.lastChild, NodeFilter.SHOW_ALL);
   var node = walker.nextNode();
   var firstText = null;
   var foundText = null;

   while (node) {
      var nodeName = node.nodeName.toLowerCase();
      if (nodeName === "div") {
         if (isArticleContent(node)) {
            break;
         }
      }
      node = walker.nextNode();
   }
   if (!node) {
      return null;
   }

   while (node) {
      var aTextNode = isTextNode(node);
      var text = node.nodeValue;
      var nodeName = node.nodeName.toLowerCase();
      if (isTitle(node)) {
         var text = getTextContent(node);
         if (containsText(text, value)) {
            firstText = text;
         }
         walker.nextNode();
         node = walker.nextNode();
         continue;
      } else if (nodeName === "div") {
         node = walker.nextNode();
         continue;
      } else {
         if (isTooltip(node)) {
            node = walker.nextSibling();
            continue;
         }
         var theText = getTextContent(node);
         if (containsText(theText, value)) {
            var _isInMoreInfo = false;
            if (isInTOC(node)) {
               node = walker.nextNode();
            }
            if (isInMoreInfo(node)) {
               _isInMoreInfo = true;
            }
            var previous = node.previousSibling;
            while (previous) {
               if (isTerminalNode(previous)) {
                  break;
               }
               var previousText = getTextContent(previous);
               if (!isEmpty(previousText)) {
                  theText = previousText + theText;
               }
               previous = previous.previousSibling;
            }
            var next = node.nextSibling;
            while (next) {
               if (isTerminalNode(next)) {
                  break;
               }
               var nextText = getTextContent(next);
               if (!isEmpty(nextText)) {
                  theText = theText + nextText;
               }
               next = next.nextSibling;
            }
            if (_isInMoreInfo) {
               firstText = theText;
            } else {
               foundText = theText;
               break;
            }
         }
         if (!aTextNode) {
            node = walker.nextNode();
            continue;
         }
      }
      node = walker.nextNode();
   }
   if (!foundText && firstText) {
      foundText = firstText;
   }
   if (foundText) {
      foundText = foundText.replace(/</g, '&lt;');
      foundText = foundText.replace(/>/g, '&gt;');
      var boldRegExp = new RegExp(value, "i");
      var boldValue = "<b>".concat(value).concat("</b>");
      foundText = foundText.replace(boldRegExp, boldValue);
      return foundText;
   } else {
      return null;
   }
}

function getDocument(theURL, list, value) {
   var text = getContextualText(theURL, value);
   if (text) {
      var theDiv = document.createElement('div');
      theDiv.setAttribute('class', 'searchDiv');
      theDiv.innerHTML = text;
      list.appendChild(theDiv);
   }
}
