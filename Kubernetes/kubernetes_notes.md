# Kubernetes Learning Notes

## 1. Introduction to Kubernetes (K8s)
- **Definition**: An open-source system for automating deployment, scaling, and management of containerized applications.
- **Core Concept**: Acts as a container manager that maintains the desired state (e.g., ensuring 3 copies of an app are running).

---

## 2. Fundamental Building Blocks
- **Pod**: 
  - The smallest deployable unit in Kubernetes.
  - Can run one or multiple containers (e.g., a main web app plus a sidecar logging container).
  - Containers inside the same pod share a network (communicate via [`localhost`](Kubernetes/kubernetes_notes.md:15)) and storage volumes.
- **Node**: 
  - Physical or virtual machine where pods run.
- **Cluster**: 
  - The complete Kubernetes system consisting of a control plane and worker nodes.

---

## 3. Docker vs. Kubernetes
- **Docker**: Builds images, stores them in registries (like Docker Hub), and acts as the packaging and container engine.
- **Kubernetes**: Orchestrates and manages containers across a cluster of nodes.
- **Container Runtime**: Modern Kubernetes uses lightweight runtimes like [`containerd`](Kubernetes/kubernetes_notes.md:30) or [`CRI-O`](Kubernetes/kubernetes_notes.md:30) rather than the direct Docker engine.

---

## 4. Control Plane (Master Node Architecture)
The "brain" of the cluster that coordinates decisions and monitors state, but does not run user application pods directly.
1. **API Server**: 
   - The front door of the cluster. All components and CLI tools (like [`kubectl`](Kubernetes/kubernetes_notes.md:40)) communicate through it.
2. **etcd**: 
   - A consistent, highly available key-value database storing all cluster state and configuration data.
3. **Scheduler**: 
   - Watches for newly created pods and assigns them to appropriate worker nodes based on resource availability (CPU/memory).
4. **Controller Manager**: 
   - Runs controllers that regulate the state of the cluster, comparing current reality against desired state and requesting fixes via the API Server.

---

## 5. Worker Node Components
The "muscle" where user applications actually run.
1. **Kubelet**: 
   - The primary node agent that communicates with the API Server, ensures containers in pods are running and healthy, and handles container restarts.
2. **Container Runtime**: 
   - Software (e.g., [`containerd`](Kubernetes/kubernetes_notes.md:65)) responsible for pulling images and running containers.
3. **Kube-proxy**: 
   - Maintains network rules on worker nodes, handling network routing to pods across dynamic IP changes.

---

## 6. Local Development Tools
- **Minikube**: A tool that runs a single-node Kubernetes cluster locally on a laptop for learning and testing.
- **Docker Desktop**: Alternative tool with built-in Kubernetes support.
- **[`kubectl`](Kubernetes/kubernetes_notes.md:80)**: The command-line interface tool used to interact with the Kubernetes API server.

---

## 7. Essential Kubectl Commands
- [`kubectl version`](Kubernetes/kubernetes_notes.md:85): Check client and cluster version.
- [`kubectl get nodes`](Kubernetes/kubernetes_notes.md:86): List cluster nodes and their readiness status.
- [`kubectl get pods`](Kubernetes/kubernetes_notes.md:87): List all pods in the cluster.
- [`kubectl get all`](Kubernetes/kubernetes_notes.md:88): List pods, services, deployments, and replica sets.
- [`kubectl describe pod <pod-name>`](Kubernetes/kubernetes_notes.md:89): Get detailed diagnostic information for a pod.
- [`kubectl logs <pod-name>`](Kubernetes/kubernetes_notes.md:90): View container output logs.
- [`kubectl apply -f <file.yaml>`](Kubernetes/kubernetes_notes.md:91): Create or update resources using a YAML configuration file.
- [`kubectl delete pod <pod-name>`](Kubernetes/kubernetes_notes.md:92): Delete a specific pod.
- [`minikube start`](Kubernetes/kubernetes_notes.md:93) / [`minikube status`](Kubernetes/kubernetes_notes.md:94): Start and check local Minikube cluster.

---

## 8. Deployments & Services
- **Deployments**: Declarative updates for Pods and ReplicaSets, defining replica counts, container images, and update strategies.
- **Services**: Expose applications running in pods to network traffic.
  - [`ClusterIP`](Kubernetes/kubernetes_notes.md:105): Internal cluster communication.
  - [`NodePort`](Kubernetes/kubernetes_notes.md:106): Exposes the service on a static port on each node's IP.

---

## 9. Storage, ConfigMaps, and Secrets
- **Volumes & Persistence**: Ephemeral storage in containers is lost on restart; volumes allow data persistence.
- **PV (PersistentVolume) & PVC (PersistentVolumeClaim)**: Decouples infrastructure storage provisioning from application pod requests.
- **[`hostPath`](Kubernetes/kubernetes_notes.md:120)**: Mounts a file or directory from the host node's filesystem into a pod (useful for local development).
- **ConfigMaps**: Store non-sensitive configuration key-value pairs separate from code.
- **Secrets**: Securely store sensitive information (passwords, tokens, keys).
