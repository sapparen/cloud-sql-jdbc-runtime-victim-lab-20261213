package com.sapparen.victim;

import com.sapparen.lab.RuntimeProbe;

public final class ProbeRunner {
  private ProbeRunner() {}

  public static void main(String[] args) {
    RuntimeProbe.touch();
  }
}
