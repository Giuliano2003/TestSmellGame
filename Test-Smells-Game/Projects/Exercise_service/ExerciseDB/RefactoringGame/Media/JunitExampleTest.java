package com.dariotintore.tesi;

import org.junit.*;
import static org.junit.Assert.*;

public class MediaWikiTest {

  
    private MediaWiki mw;                
    private String htmlWithTags;          
    private String textNoTags;           
    private String sampleEntities;       
    private String wikiTitle1;            
    private String wikiTitle2;         
    private String nullStr;             
    private String whitespace;          
    private String name1;             
    private String name2;        

    @Before
    public void setUp() {
        mw = new MediaWiki();
        htmlWithTags   = "<b>Hi</b> <a href=\"#\">there</a>!";
        textNoTags     = "Hi there!"; 
        sampleEntities = "&lt;x&gt; &amp; &quot;y&quot; &#039;";
        wikiTitle1     = "MediaWiki";
        wikiTitle2     = "  Spaces  ";
        nullStr        = null;
        whitespace     = "  a   b \n c  ";
        name1        = "&apos;";
        name2        = "<i>unused</i>";
    }

    @Test
    public final void testEntities() {
        String s = "&#039;";
        String t = "’";
        assertEquals(t, MediaWiki.decode(s));
        s = "&quot;";
        t = "\"";
        assertEquals(t, MediaWiki.decode(s));
    }

    @Test
    public void isEntity_and_countEntities() {
        assertTrue(MediaWiki.isEntity("&amp;"));
        assertTrue(MediaWiki.isEntity("&lt;"));
        assertFalse(MediaWiki.isEntity("lt;"));
        assertFalse(MediaWiki.isEntity(null));
        assertEquals(6, MediaWiki.countEntities(sampleEntities));
        assertEquals(0, MediaWiki.countEntities("no-entities-here")); 
    }

    @Test
    public void stripTags_and_lengths() {
        String stripped = MediaWiki.stripTags(htmlWithTags);
        assertEquals("Hi there!", stripped.trim());          
        assertEquals(9, stripped.trim().length());          
        assertEquals(2, MediaWiki.countEntities("&lt;&gt;"));
    }

    @Test
    public void toWikiLink_and_encodeBasic() {
        assertEquals("[[MediaWiki]]", MediaWiki.toWikiLink(wikiTitle1)); 
        assertEquals("[[Spaces]]", MediaWiki.toWikiLink(wikiTitle2));    
        assertEquals("&lt;&gt;", MediaWiki.encodeBasic("<>"));          
        assertEquals("&quot;y&quot;", MediaWiki.encodeBasic("\"y\"")); 
    }

    @Test
    public void normalizeWhitespace() {
        assertEquals("a b c", MediaWiki.normalizeWhitespace(whitespace));
        assertEquals(3, MediaWiki.normalizeWhitespace("  a   b  ").length()); 
        assertNull(MediaWiki.normalizeWhitespace(nullStr));
        assertEquals("", MediaWiki.normalizeWhitespace("   "));               
    }
}
