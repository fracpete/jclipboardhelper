/*
 * StringExample.java
 * Copyright (C) 2016-2026 University of Waikato, Hamilton, NZ
 */

package com.github.fracpete.jclipboardhelper.examples;

import com.github.fracpete.jclipboardhelper.ClipboardHelper;

/**
 * Shows how to use the library with strings.
 *
 * @author FracPete (fracpete at waikato dot ac dot nz)
 */
public class StringExample {

  public static void main(String[] args) {
    if (!ClipboardHelper.canPasteStringFromClipboard()) {
      System.out.println("No string on the clipboard, we'll just add one ourselves!");
      ClipboardHelper.copyToClipboard("Hello jclipboardhelper!");
      System.out.println(ClipboardHelper.pasteStringFromClipboard());
    }
    else {
      System.out.println("This is what we found on the clipboard:");
      System.out.println(ClipboardHelper.pasteStringFromClipboard());
    }
  }
}
