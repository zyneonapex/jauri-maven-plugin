package com.zyneonstudios.apex.jauri.maven;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.Mojo;

/** Builds installers and archives for this system. */
@Mojo(name = "bundle")
public class BundleMojo extends AbstractMojo {

  @Override
  public void execute() throws MojoFailureException {
    throw new MojoFailureException("jauri:bundle is not implemented yet");
  }
}
