FROM mcr.microsoft.com/devcontainers/base:ubuntu-22.04

# Install dependencies and configure the official Adoptium (Temurin) repository
RUN apt-get update && apt-get install -y \
    maven \
    curl \
    wget \
    zstd \
    gnupg \
    lsb-release \
    && mkdir -p /etc/apt/keyrings \
    && wget -O - https://packages.adoptium.net/artifactory/api/gpg/key/public \
       | tee /etc/apt/keyrings/adoptium.asc \
    && echo "deb [signed-by=/etc/apt/keyrings/adoptium.asc] https://packages.adoptium.net/artifactory/deb $(lsb_release -cs) main" \
       | tee /etc/apt/sources.list.d/adoptium.list \
    && apt-get update \
    && apt-get install -y temurin-25-jdk \
    && rm -rf /var/lib/apt/lists/*

# Create a symlink that works across architectures
RUN ln -s "$(ls -d /usr/lib/jvm/temurin-25-jdk-* | head -n 1)" /usr/lib/jvm/java-25

ENV JAVA_HOME=/usr/lib/jvm/java-25
ENV PATH="${JAVA_HOME}/bin:${PATH}"
