FROM jenkins/jenkins:lts-jdk17

USER root

RUN apt-get update \
    && apt-get install -y --no-install-recommends \
       git \
       maven \
       ca-certificates \
       curl \
    && rm -rf /var/lib/apt/lists/*

# Install Docker CLI from the official Docker CLI image
COPY --from=docker:cli /usr/local/bin/docker /usr/local/bin/docker

USER jenkins