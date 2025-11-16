SUMMARY = "Base image for NVIDIA Jetson"
DESCRIPTION = "Custom image based on core-image-full-cmdline with platform-specific additions"

LICENSE = "MIT"

inherit core-image

# Start with full command-line base
IMAGE_FEATURES += "ssh-server-openssh"
IMAGE_FEATURES += "package-management"
IMAGE_FEATURES += "debug-tweaks"

# Core packages
IMAGE_INSTALL:append = " \
    kernel-modules \
    u-boot-fw-utils \
    dtc \
    i2c-tools \
    spitools \
    mtd-utils \
    can-utils \
    ethtool \
    iperf3 \
    tcpdump \
    strace \
    gdbserver \
    python3 \
    python3-pip \
    git \
    vim \
    htop \
"

# Platform-specific kernel and bootloader
IMAGE_INSTALL:append = " \
    linux-custom \
    u-boot-custom \
    device-tree-jetson \
"

# Additional development tools
IMAGE_INSTALL:append = " \
    cmake \
    make \
    gcc \
    g++ \
"

# Set root password for debugging (remove for production)
# Password: root
EXTRA_USERS_PARAMS = "usermod -P root root;"

COMPATIBLE_MACHINE = "clara-agx-xavier-devkit|jetson-agx-orin-devkit|jetson-agx-orin-devkit-industrial|jetson-agx-xavier-devkit|jetson-agx-xavier-industrial|jetson-orin-nano-devkit|jetson-orin-nano-devkit-nvme|jetson-xavier-nx-devkit|jetson-xavier-nx-devkit-emmc|p3509-a02-p3767-0000|p3737-0000-p3701-0004|p3737-0000-p3701-0005|p3768-0000-p3767-0000|p3768-0000-p3767-0001|p3768-0000-p3767-0004"
