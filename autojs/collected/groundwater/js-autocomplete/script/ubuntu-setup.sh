# nvidia
sudo apt install -y software-properties-common
sudo add-apt-repository ppa:graphics-drivers
sudo apt update
sudo apt purge nvidia-*
sudo apt autoremove -y --purge
sudo apt install -y ubuntu-drivers-common
sudo ubuntu-drivers devices | grep recommended
sudo apt install -y nvidia-driver-430

# docker
# https://www.digitalocean.com/community/tutorials/how-to-install-and-use-docker-on-ubuntu-18-04
sudo apt install -y apt-transport-https ca-certificates curl software-properties-common
curl -fsSL https://download.docker.com/linux/ubuntu/gpg | apt-key add -
sudo add-apt-repository "deb [arch=amd64] https://download.docker.com/linux/ubuntu bionic stable"
sudo apt update
sudo apt-cache policy docker-ce
sudo apt install -y docker-ce
sudo usermod -aG docker ${USER}

# nvidia-docker
# https://medium.com/@sh.tsang/docker-tutorial-5-nvidia-docker-2-0-installation-in-ubuntu-18-04-cb80f17cac65
curl -s -L https://nvidia.github.io/nvidia-docker/gpgkey | apt-key add -
distribution=$(. /etc/os-release;echo $ID$VERSION_ID)
curl -s -L https://nvidia.github.io/nvidia-docker/$distribution/nvidia-docker.list | tee /etc/apt/sources.list.d/nvidia-docker.list
sudo apt update
sudo apt install -y nvidia-docker2
sudo pkill -SIGHUP dockerd

docker run --runtime=nvidia --rm nvidia/cuda nvidia-smi

# nvtop
sudo apt install -y cmake libncurses5-dev libncursesw5-dev git
git clone https://github.com/Syllo/nvtop.git
mkdir nvtop/build
cd nvtop/build
cmake .. -DNVML_RETRIEVE_HEADER_ONLINE=True
make
sudo make install

# nodejs
# https://github.com/nodesource/distributions
curl -sL https://deb.nodesource.com/setup_12.x | sudo -E bash -
sudo apt-get install -y nodejs

# python
sudo apt install -y python python3 python3-distutils python-pip
sudo pip install virtualenv

# Run Something

# https://ngc.nvidia.com/catalog/containers/nvidia:tensorflow
docker pull nvcr.io/nvidia/tensorflow:19.04-py3
nvidia-docker run -e TF_ENABLE_AUTO_MIXED_PRECISION=1 --shm-size=1g --ulimit memlock=-1 --ulimit stack=67108864 -it --rm -v $PWD:/c --workdir /c nvcr.io/nvidia/tensorflow:19.04-py3

# tensorflow
# https://www.tensorflow.org/install/source#gpu_support_2
docker run --runtime=nvidia -it -w /tensorflow -v $PWD:/mnt -e HOST_PERMS="$(id -u):$(id -g)" tensorflow/tensorflow:nightly-devel-gpu-py3 bash
