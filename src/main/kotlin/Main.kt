package cloud.dashops

import io.kubernetes.client.openapi.ApiClient
import io.kubernetes.client.openapi.ApiException
import io.kubernetes.client.openapi.apis.CoreV1Api
import io.kubernetes.client.util.Config
import java.io.IOException
import io.kubernetes.client.openapi.Configuration



object Main {
  @Throws(IOException::class, ApiException::class)
  @JvmStatic
  fun main(args: Array<String>) {
    val client: ApiClient? = Config.defaultClient()
    Configuration.setDefaultApiClient(client)

    val api = CoreV1Api()
    val list = api.listPodForAllNamespaces(null, null, null, null, null, null, null, null, null, false)

    // System namespaces to exclude
    val systemNamespaces = setOf("kube-system", "kube-public", "kube-node-lease")

    for (item in list.items) {
      val namespace = item.metadata?.namespace
      if (namespace !in systemNamespaces) {
        println(item.metadata?.name ?: "unknown")
      }
    }
  }
}
