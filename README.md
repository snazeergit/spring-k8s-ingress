# Spring-K8S-Ingress

This application dive deep into Kubernetes Ingress and Ingress Controllers.
You'll gain a clear understanding of these concepts through detailed explanations and hands-on examples.
We'll create two different microservices, so you can follow along step-by-step and try it out yourself using a course
and blogs application.

### What We Will Learn:

* What is Ingress Controller?
* Why we need this Ingress Controller?
* Realtime Problem statement ?
* Hands-on example using (Spring Boot + Docker + K8s & NGINX)

### Get Started

1. Start the Minikube and enable NGINX Ingress.

   ```bash
   minikube start --driver=vfkit
   minikube addons enable ingress
   ```

2. Building docker image and load them to minikube's container runtime.

   ```bash
   cd blog-service
   docker build -t blog-service:1.0 .
   minikube image load blog-service:1.0
   cd ../course-service
   docker build -t course-service:1.0 .
   minikube image load course-service:1.0
   ```

3. Apply the Deployment and Service objects to kubernetes cluster and list all the requested resources.

   ```bash
   cd blog-service
   kubectl apply -f k8s-config.yaml
   cd ../course-service
   kubectl apply -f k8s-config.yaml
   kubectl get all
   ```

4. Run this command to append the entry to /etc/hosts file. So that any request come to the domain javatechie.com will be routed to minikube's IP.

   ```bash
   MINIKUBE_IP=$(minikube ip)
   echo "$MINIKUBE_IP javatechie.com" | sudo tee -a /etc/hosts
   echo "Added $MINIKUBE_IP javatechie.com to /etc/hosts"
   cat /etc/hosts
   ```

5. Apply ingress object to kubernetes cluster.

   ```bash
   kubectl apply -f ingress.yaml
   ```
   
6. Invoke the endpoints:

   `ingress.yaml` routes `/api/v1/blog` to `blog-service` and `/api/v1/course` to `course-service` using prefix paths.

   `http://javatechie.com/api/v1/blog/allBlogs`

   `http://javatechie.com/api/v1/course/allCourses`

7. Delete the Deployments, Services, Ingress, and their Pods.

   ```bash
   kubectl delete -f blog-service/k8s-config.yaml
   kubectl delete -f course-service/k8s-config.yaml
   kubectl delete -f ingress.yaml
   ```

8. Stop Minikube.

   ```bash
   minikube stop
   ```
