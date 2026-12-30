/*
 * Copyright 2023-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.infinispan.spring.ai.vectorstore.autoconfigure;

import org.jspecify.annotations.Nullable;

import org.springframework.ai.vectorstore.properties.CommonVectorStoreProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.DeprecatedConfigurationProperty;

/**
 * Configuration properties for Infinispan Vector Store.
 */
@ConfigurationProperties(prefix = InfinispanVectorStoreProperties.CONFIG_PREFIX)
public class InfinispanVectorStoreProperties extends CommonVectorStoreProperties {

	/**
	 * Configuration prefix for Spring AI VectorStore Infinispan.
	 */
	public static final String CONFIG_PREFIX = "spring.ai.vectorstore.infinispan";

	@Nullable private Boolean registerSchema;

	@Nullable private Boolean createStore;

	@Nullable private String storeName;

	@Nullable private String storeConfig;

	@Nullable private Integer distance;

	@Nullable private String similarity;

	@Nullable private String schemaFileName;

	@Nullable private String packageName;

	@Nullable private String itemName;

	@Nullable private String metadataItemName;

	public @Nullable String getStoreName() {
		return this.storeName;
	}

	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}

	public @Nullable String getStoreConfig() {
		return this.storeConfig;
	}

	public void setStoreConfig(String storeConfig) {
		this.storeConfig = storeConfig;
	}

	/**
	 * @deprecated has no effect, searches use the {@code topK} value of the request
	 */
	@Deprecated
	@DeprecatedConfigurationProperty(reason = "Has no effect, searches use the topK value of the request.")
	public @Nullable Integer getDistance() {
		return this.distance;
	}

	public void setDistance(Integer distance) {
		this.distance = distance;
	}

	public @Nullable String getSimilarity() {
		return this.similarity;
	}

	public void setSimilarity(String similarity) {
		this.similarity = similarity;
	}

	public @Nullable String getSchemaFileName() {
		return this.schemaFileName;
	}

	public void setSchemaFileName(String schemaFileName) {
		this.schemaFileName = schemaFileName;
	}

	public @Nullable String getPackageName() {
		return this.packageName;
	}

	public void setPackageName(String packageName) {
		this.packageName = packageName;
	}

	public @Nullable String getItemName() {
		return this.itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public @Nullable String getMetadataItemName() {
		return this.metadataItemName;
	}

	public void setMetadataItemName(String metadataItemName) {
		this.metadataItemName = metadataItemName;
	}

	public @Nullable Boolean getRegisterSchema() {
		return this.registerSchema;
	}

	public void setRegisterSchema(Boolean registerSchema) {
		this.registerSchema = registerSchema;
	}

	public @Nullable Boolean getCreateStore() {
		return this.createStore;
	}

	public void setCreateStore(Boolean createStore) {
		this.createStore = createStore;
	}

}
