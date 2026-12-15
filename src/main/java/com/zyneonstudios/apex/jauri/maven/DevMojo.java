package com.zyneonstudios.apex.jauri.maven;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.Mojo;

/** Runs the frontend server and the app in development mode. */
@Mojo(name = "dev")
public class DevMojo extends AbstractMojo {

  @Override
  public void execute() throws MojoFailureException {
    throw new MojoFailureException("jauri:dev is not implemented yet");
  }
}
