/*
 * Util.java
 * Copyright (C) 2026 University of Waikato, Hamilton, New Zealand
 */

package com.github.fracpete.requests4j.core;

import java.io.Closeable;

/**
 * Helper class.
 *
 * @author fracpete (fracpete at waikato dot ac dot nz)
 */
public class Util {

  /**
   * Instead of using try-resource, close them manually with this call.
   *
   * @param obj		the Closeable object to close
   */
  public static void closeQuietly(Closeable obj) {
    try {
      if (obj != null) {
	obj.close();
      }
    }
    catch (Exception e) {
      // ignored
    }
  }
}
