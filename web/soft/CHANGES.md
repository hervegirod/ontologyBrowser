# History

## Version 1.6.19.2
- Use MDIUtilities 1.3.30
- Use jEditor 1.2.42
- Fix a regression in the SPARQL syntax where IRIs where not correctly parsed
- Improve the SPARQL syntax for the NOT IN and NOT EXISTS expressions
- Fix the jsoup.jar library not included in the help distribution
- Fix the swing or JavaFX help library throwing an exception if the jsoup library is not provided in the Classpath
- Add the inherit attribute for javadoc, pydoc, and qtdoc

## Version 1.6.19.1
- Use jEditor 1.2.40
- Improve the Turtle and SPARQL syntaxes for IRI expressions (such as &lt;http://my/page&gt;)
- Improve the pre css syntax for String literals
- Improve the pre css syntax for @import declarations
- Improve the pre css syntax for some selector declarations of the pattern &lt;name&gt;.&lt;selector&gt;
- Add a configuration property to force the HTTP links checking to fail
- Write an invalid link for invalid URL paths rather than nothing
- Make sure the errors are sorted according to their line number
- Allow to write the article titles in italic in the html result
- Allow to edit the keepCase and italic properties of articles titles in the editor

## Version 1.6.19
- Use MDIUtilities 1.3.29
- Use jSoup 1.23.2
- Use jEditor 1.2.39
- Emit a parsing error for invalid URL paths (for example ttps:/my/website) avoiding to crash with an exception when writing the wiki
- Allow invisible characters by default for the pre Turtle syntax
- Fix the pre Turtle syntax

## Version 1.6.18
- Fix SonarQube warnings in the initSearch.js function
- Add a fullTextSearchResultContext property allowing to not put in the full text search results the context of each result
- Fix the pre syntax spans for the theme-based HTML content having some incorrect colors 
- Add the context for each result in async methods to create the full text search result page incrementally and not block the page before all context has been computed
- Lots of improvements for the full text search result context creation. In both the html and Help format, the results in both the formats should also be identical
- Allow to set the article version for an article in the editor
- Fix the back button leading to a NPE in the JavaFX help viewer
- Fix the Swing help manager not showing the search context in the Swing Help viewer
- Use jEditor 1.2.38
- Use jSoup 1.23.1
- Use jDependency 1.4.14
- Use scriptHelper 1.6.12.1
- Use MDIUtilities 1.3.28
- Replace the HTTPServer source code by the https://github.com/hervegirod/HTTPServer library
- Fix the pre SPARQL syntax
- Allow to edit version files in the editor
- Specify the default text for a resource element if the resource is accessed through an id and no text is defined 
- Fix the html and text resource files having syntax coloring applied in the help format
- Fix the XML help database leading to an invalid XML file and an exception in the help system if some special characters are in the articles description or titles 

## Version 1.6.17
- Use MDIUtilities 1.3.26
- Use jSoup 1.22.1
- Use jEditor 1.2.36.1
- Add the version property
- Add the articleVersion property
- Allow to add a left and right footer
- Fix a SonarQube warning in the initSearch.js function
- Fix the full text search including an undefined article if some results lead to the index
- Improve the full text search feature, allowing the show the context of the each result
- Add an http server to serve the content of the wiki (the regular way to open the wiki still work and I don't intend to remove it)
- Don't delete the http server from the output directory when cleaning the output of the wiki
- Ensure that the results of the full text search are property highlighted in the Help component
- Ensure that the generated StyleSheet theme file generated in the GUI has a css extension
- Fix the inputs selection popup in the GUI not shown at the position of the GUI
- Fix cases where there would be an exception if the content of an empty argument method in the javadoc element would have spaces
- Add a type of file which allows to specify the version of the wiki
- Ensure that text decorations can be applied on other elements than just plain text

## Version 1.6.16
- Use MDIUtilities 1.3.21
- Use jDependency 1.4.11
- Use scriptHelper 1.6.12
- Explain more clearly the requirements for the editor
- Add an attribute in the anchor element to allow not to print anything in the anchor
- Fix fatal errors for XML files not showing the associated file in the error window 
- Add the tocMaxLevel property to configure globally the maximum level of titles which will be written in the Table of content
- Allow to specify the maximum level of titles which will be written in the Table of content of an article
- Protect the help content viewer against invalid xml zip file content
- Avoid to generate invalid articles description or titles in the help xml database when there are characters which should be escaped
- Allow to add member arguments names in methods declarations for the javadoc element
- Fix the parser not taking into account elements which are not in any paragraphs if there is a paragraph at the beginning of an article
- Fix the defaultHTTPTimeout property value not reset in the configuration
- Add the defaultArchiveURLHTTPTimeout property
- Add a spacer element
- Fix cases where text color inside pre would not be taken into account
- Fix a few layout problems with pre content
- Improve the menus filtering depending on the context in the editor

## Version 1.6.15
- Use MDIUtilities 1.3.19
- Change the color of the simple borders to make them more visible
- Explain in the wiki the libraries dependencies for the help system

## Version 1.6.14
- Use MDIUtilities 1.3.18
- Use jDependency 1.4.9
- Fix the elements after an archiveurl element not being correctly parsed
- Increase the lisibility of tree segments