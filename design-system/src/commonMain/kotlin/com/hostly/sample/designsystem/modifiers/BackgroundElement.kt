package com.hostly.sample.designsystem.modifiers

import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.platform.InspectorInfo
import com.hostly.sample.designsystem.indication.VisualIndicationState
import com.hostly.sample.designsystem.styles.BackgroundStyle

internal data class BackgroundElement(
  val style: BackgroundStyle,
  val indicationState: VisualIndicationState,
) : ModifierNodeElement<BackgroundNode>() {
  override fun create() = BackgroundNode(style, indicationState)

  override fun update(node: BackgroundNode) {
    node.style = style
    node.indicationState = indicationState
    node.refresh(animate = true)
  }

  override fun InspectorInfo.inspectableProperties() {
    name = "background"
    properties["style"] = style
  }
}
